package com.example.robotgui;

import java.io.*;
import java.util.ArrayList;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * This class represents the main interface of the Robot Simulator, which allows users to interact
 * with the robot arena, manage robots, and configure the simulation through a JavaFX-based graphical user interface (GUI).
 *
 * @author LiuYuhao
 */
public class RobotInterface extends Application {
    private AnimationTimer timer;      // Timer to drive the simulation loop.
    private MyCanvas mc;               // Custom canvas to render the simulation.
    private VBox rtPane;               // Vertical box for displaying status information about robots.
    private RobotArena ra;             // The robot arena where robots interact.
    private TextArea logArea;          // Area for displaying log messages.
    private Robot selectedRobot = null; //Select robot to delete

    /**
     * Displays an 'About' dialog containing information about the simulator and robot types.
     */
    protected void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("RobotArena From 31808610");
        String aboutText = """
                LYH's JavaFX Demonstrator

                This simulator includes the following types of robots and their functional descriptions:

                1. **SimpleRobot**
                   - Function: Moves at a fixed speed and direction, detects boundary collisions and adjusts direction, inflicts one damage and changes color for obstacle robots per collision.

                2. **WhiskerRobot**
                   - Function: Equipped with whiskers for detecting obstacles and other robots, adjusts movement direction upon whisker collision, and whisker collisions with DevourerRobots do not result in being eaten.

                3. **BeamRobot**
                   - Function: Emits beams to detect ahead; changes movement direction upon beam collision, and tracks the closest robot to itself.

                4. **ObstacleRobot**
                   - Function: Acts as a stationary obstacle, can be collided with by other robots, can only be destroyed by SimpleRobots and DevourerRobots, has health points, and dies when health reaches zero.

                5. **DevourerRobot**
                   - Function: Actively seeks out and devours robots or obstacles smaller than itself, grows in size and gains energy after devouring, has an energy consumption mechanism, and dies when energy is depleted.

                © 2024 LYH. All rights reserved.""";

        // Display multi-line text in a TextArea
        alert.setContentText("");
        TextArea textArea = new TextArea(aboutText);
        textArea.setWrapText(true);
        textArea.setEditable(false);
        textArea.setPrefWidth(600);
        textArea.setPrefHeight(400);
        alert.getDialogPane().setContent(textArea);

        alert.showAndWait();
    }

    /**
     * Logs a message to the GUI log area.
     *
     * @param message The message to display in the log area.
     */
    protected void logMessage(String message) {
        logArea.appendText(message + "\n"); // Append the message and add a new line
    }

    /**
     * Sets mouse event handlers for interacting with robots on the canvas.
     * Allows users to select, drag, and release obstacles.
     * Allows users to click and delete robots
     *
     * @param canvas The canvas on which the robots are drawn.
     */

    protected void setMouseEvent(Canvas canvas) {
        final ObstacleRobot[] selectedObstacle = {null}; // Store the selected obstacle robot
        final boolean[] isDragging = {false};           // Track if a dragging operation is ongoing

        // Mouse press event: Select either an obstacle or a general robot
        canvas.setOnMousePressed(event -> {
            double mouseX = event.getX();
            double mouseY = event.getY();

            // Reset dragging flag
            isDragging[0] = false;

            // Check for obstacles first
            selectedObstacle[0] = ra.getObstacleRobotAt(mouseX, mouseY);
            if (selectedObstacle[0] != null) {
                selectedRobot = selectedObstacle[0]; // Treat obstacle as a selected robot for deletion
                logMessage("Selected Obstacle at: (" + selectedObstacle[0].getX() + ", " + selectedObstacle[0].getY() + ")");
                return; // Skip checking for general robots if an obstacle is found
            }

            // Check for general robots
            selectedRobot = ra.getRobotAt(mouseX, mouseY);
            if (selectedRobot != null) {
                logMessage("Selected Robot ID: " + selectedRobot.getID());
            } else {
                logMessage("No robot or obstacle selected.");
            }

            drawWorld(); // Redraw to visually indicate the selection
        });

        // Mouse drag event: Handle dragging of obstacles only
        canvas.setOnMouseDragged(event -> {
            if (selectedObstacle[0] != null) {
                isDragging[0] = true; // Mark dragging as true
                double mouseX = event.getX();
                double mouseY = event.getY();

                // Update the obstacle's position
                selectedObstacle[0].setPosition(mouseX, mouseY);
                drawWorld(); // Redraw the world with updated obstacle position
            }
        });

        // Mouse release event: Release the selected objects without deleting
        canvas.setOnMouseReleased(event -> {
            if (selectedObstacle[0] != null && isDragging[0]) {
                logMessage("Obstacle moved to: (" + selectedObstacle[0].getX() + ", " + selectedObstacle[0].getY() + ")");
                selectedObstacle[0] = null; // Deselect the obstacle
            }

            drawWorld(); // Redraw the world after changes
        });
    }




    /**
     * Creates and configures a menu bar with options for interacting with the simulation.
     *
     * @return The configured MenuBar.
     */
    protected MenuBar setMeau() {
        MenuBar menuBar = new MenuBar();
        Menu mFile = new Menu("File");

        // Menu items for file operations
        MenuItem mExit = new MenuItem("Exit");
        MenuItem mSave = new MenuItem("Save Configuration");
        MenuItem mLoad = new MenuItem("Load Configuration");

        // Exit operation: Stop the timer and exit the application
        mExit.setOnAction(event -> {
            timer.stop();  // Stop the simulation timer
            System.exit(0);  // Exit the application
        });

        // Save configuration operation: Save the current robot configuration to a file
        mSave.setOnAction(event -> saveConfiguration());

        // Load configuration operation: Load a saved robot configuration from a file
        mLoad.setOnAction(event -> {
            loadConfiguration();
            drawWorld();
            drawStatus();
        });

        mFile.getItems().addAll(mSave, mLoad, new SeparatorMenuItem(), mExit);

        // Help menu: Shows the "About" dialog
        Menu mHelp = new Menu("Help");
        MenuItem mAbout = new MenuItem("About");
        mAbout.setOnAction(actionEvent -> showAbout());
        mHelp.getItems().addAll(mAbout);

        menuBar.getMenus().addAll(mFile, mHelp);
        return menuBar;
    }

    /**
     * Creates and configures a set of buttons for controlling the simulation.
     * Allows users to start, stop, and add robots to the arena.
     *
     * @return The configured HBox containing the control buttons.
     */
    protected HBox setButtons() {
        Button btnStart = new Button("Start");
        btnStart.setOnAction(event -> timer.start());  // Start the simulation timer

        Button btnStop = new Button("Pause");
        btnStop.setOnAction(event -> timer.stop());   // Stop the simulation timer

        Button btnAddSimple = new Button("SimpleRobot");
        btnAddSimple.setOnAction(event -> {
            ra.addSimpleRobot();  // Add a SimpleRobot to the arena
            drawWorld();
        });

        Button btnAddWhisker = new Button("WhiskerRobot");
        btnAddWhisker.setOnAction(event -> {
            ra.addWhiskerRobot();  // Add a WhiskerRobot to the arena
            drawWorld();
        });

        Button btnAddBeamRobot = new Button("BeamRobot");
        btnAddBeamRobot.setOnAction(event -> {
            ra.addBeamRobot();  // Add a BeamRobot to the arena
            drawWorld();
        });

        Button btnAddObstacle = new Button("Obstacle");
        btnAddObstacle.setOnAction(event -> {
            ra.addObstacle();  // Add an ObstacleRobot to the arena
            drawWorld();
        });

        Button btnAddDevourer = new Button("DevourerRobot");
        btnAddDevourer.setOnAction(event -> {
            ra.addDevourerRobot();  // Add a DevourerRobot to the arena
            drawWorld();
        });

        Button btnDelete = new Button("Delete Selected");
        btnDelete.setOnAction(event -> {
            if (selectedRobot != null) {
                ra.removeRobot(selectedRobot); // Remove the selected robot from the arena
                logMessage("Deleted Robot ID: " + selectedRobot.getID()); // Log the deletion
                selectedRobot = null; // Clear the selection
                drawWorld(); // Redraw the world after deletion
            } else {
                logMessage("No robot selected to delete."); // Log if no robot is selected
            }
        });


        // Return a horizontal box containing the buttons for simulation control and robot addition
        return new HBox(new Label("Run: "), btnStart, btnStop, new Label("Add: "), btnAddSimple, btnAddWhisker, btnAddBeamRobot, btnAddObstacle, btnAddDevourer,btnDelete);
    }

    /**
     * Redraws the entire world by clearing the canvas and rendering the boundary and robots.
     */
    public void drawWorld() {
        mc.clearCanvas();   // Clear the canvas
        mc.drawBoundary();  // Draw the arena boundary
        ra.drawArena(mc,selectedRobot);   // Draw all the robots in the arena
    }

    /**
     * Updates the status panel with descriptions of all the robots in the arena.
     */
    public void drawStatus() {
        rtPane.getChildren().clear();  // Clear the current status labels
        ArrayList<String> allBs = ra.describeAll();
        for (String s : allBs) {
            Label l = new Label(s);   // Convert each robot description to a label
            rtPane.getChildren().add(l);  // Add the label to the status panel
        }
    }

    /**
     * Starts the JavaFX application and initializes the user interface elements.
     *
     * @param primaryStage The primary stage for the JavaFX application.
     */

    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("LYHs attempt at Simulating Robots");
        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(10, 20, 10, 20));

        bp.setTop(setMeau());  // Set the top menu bar

        // Create the canvas for the robot arena
        Group root = new Group();
        Canvas canvas = new Canvas(1000, 1000);
        root.getChildren().add(canvas);

        mc = new MyCanvas(canvas.getGraphicsContext2D(), 1000, 1000);
        setMouseEvent(canvas);  // Setup mouse event handlers for canvas

        // Create the status panel for robot descriptions
        rtPane = new VBox();
        rtPane.setAlignment(Pos.TOP_LEFT);
        rtPane.setPadding(new Insets(5));
        rtPane.setPrefWidth(300); // Set a preferred width for the status panel

        // Use a SplitPane to divide the canvas and the status panel
        SplitPane leftPane = new SplitPane();
        leftPane.setOrientation(Orientation.HORIZONTAL);
        leftPane.getItems().addAll(root, rtPane);
        leftPane.setDividerPositions(0.7); // Adjust the divider position (70% canvas, 30% status panel)
        bp.setLeft(leftPane); // Set the split pane on the left

        // Create the log area
        logArea = new TextArea();
        logArea.setPrefHeight(8);
        logArea.setEditable(false);
        logArea.setWrapText(true);

        VBox logPane = new VBox(new Label("Log Messages:"), logArea);
        logPane.setPadding(new Insets(10));
        logPane.setPrefWidth(300);  // Set a width for the log area
        bp.setRight(logPane);  // Set the log pane on the right side

        ra = new RobotArena(1000, 1000, this::logMessage);
        drawWorld();  // Draw the initial world

        // Create the simulation timer to control the simulation updates
        timer = new AnimationTimer() {
            @Override
            public void handle(long currentNanoTime) {
                ra.checkRobots();   // Check the robots' states
                ra.adjustRobots();  // Adjust robot behaviors

                drawWorld();  // Redraw the world with updated robot positions
                drawStatus(); // Update the status panel
            }
        };

        // Set the control buttons at the bottom
        bp.setBottom(setButtons());

        // Create the scene and bind the pane's size to the scene
        Scene scene = new Scene(bp, 1300, 1000);  // Adjusted width to accommodate the log area
        bp.prefHeightProperty().bind(scene.heightProperty());
        bp.prefWidthProperty().bind(scene.widthProperty());

        primaryStage.setScene(scene);
        primaryStage.show();
    }


    /**
     * Saves the current robot configuration to a text file.
     * Serializes each robot's data and writes it to the file.
     */
    protected void saveConfiguration() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Configuration");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fileChooser.showSaveDialog(null);
        if (file != null) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (Robot robot : ra.getAllRobots()) {
                    String line = serializeRobot(robot);  // Serialize each robot
                    writer.write(line);
                    writer.newLine();
                }
                showAlert(Alert.AlertType.INFORMATION, "Save Successful", "Configuration saved successfully.");
            } catch (IOException e) {
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Save Failed", "Failed to save configuration.");
            }
        }
    }

    /**
     * Serializes a robot's data into a comma-separated string.
     *
     * @param robot The robot to be serialized.
     * @return A string representing the robot's data.
     */
    protected String serializeRobot(Robot robot) {
        StringBuilder sb = new StringBuilder();
        if (robot instanceof SimpleRobot && !(robot instanceof WhiskerRobot) && !(robot instanceof BeamRobot)) {
            sb.append("SimpleRobot");
            sb.append(",").append(robot.getX());
            sb.append(",").append(robot.getY());
            sb.append(",").append(robot.getRad());
            sb.append(",").append(robot.angle);
            sb.append(",").append(((SimpleRobot) robot).getSpeed());
        } else if (robot instanceof WhiskerRobot wr) {
            sb.append("WhiskerRobot");
            sb.append(",").append(wr.getX());
            sb.append(",").append(wr.getY());
            sb.append(",").append(wr.getRad());
            sb.append(",").append(wr.angle);
            sb.append(",").append(wr.getSpeed());
            sb.append(",").append(wr.getWhiskerLength());
        } else if (robot instanceof BeamRobot br) {
            sb.append("BeamRobot");
            sb.append(",").append(br.getX());
            sb.append(",").append(br.getY());
            sb.append(",").append(br.getRad());
            sb.append(",").append(br.angle);
            sb.append(",").append(br.getBspeed());
            sb.append(",").append(br.getBeamAngle());
            sb.append(",").append(br.getBeamLength());
        } else if (robot instanceof ObstacleRobot or) {
            sb.append("ObstacleRobot");
            sb.append(",").append(or.getX());
            sb.append(",").append(or.getY());
            sb.append(",").append(or.getRad());
            sb.append(",").append(or.angle);
            sb.append(",").append(or.getSize());
            sb.append(",").append(or.getHealth());
        } else if (robot instanceof DevourerRobot dr) {
            sb.append("DevourerRobot");
            sb.append(",").append(dr.getX());
            sb.append(",").append(dr.getY());
            sb.append(",").append(dr.getRad());
            sb.append(",").append(dr.angle);
        }
        // Add more robot types if needed
        return sb.toString();
    }

    /**
     * Loads a robot configuration from a text file and deserializes it into robot objects.
     */
    protected void loadConfiguration() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load Configuration");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                ra.getAllRobots().clear(); // Clear the current robots in the arena
                String line;
                while ((line = reader.readLine()) != null) {
                    Robot robot = deserializeRobot(line);  // Deserialize robot data from the file
                    if (robot != null) {
                        ra.getAllRobots().add(robot);
                    }
                }
                showAlert(Alert.AlertType.INFORMATION, "Load Successful", "Configuration loaded successfully.");
            } catch (IOException e) {
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Load Failed", "Failed to load configuration.");
            }
        }
    }

    /**
     * Deserializes a robot's data from a comma-separated string into a robot object.
     *
     * @param line The serialized robot data.
     * @return The deserialized robot object.
     */
    protected Robot deserializeRobot(String line) {
        String[] parts = line.split(",");
        String type = parts[0];
        try {
            switch (type) {
                case "SimpleRobot" -> {
                    double sx = Double.parseDouble(parts[1]);
                    double sy = Double.parseDouble(parts[2]);
                    double sr = Double.parseDouble(parts[3]);
                    double sa = Double.parseDouble(parts[4]);
                    double ss = Double.parseDouble(parts[5]);
                    return new SimpleRobot(sx, sy, sr, sa, ss);
                }
                case "WhiskerRobot" -> {
                    double wx = Double.parseDouble(parts[1]);
                    double wy = Double.parseDouble(parts[2]);
                    double wr = Double.parseDouble(parts[3]);
                    double wa = Double.parseDouble(parts[4]);
                    double ws = Double.parseDouble(parts[5]);
                    return new WhiskerRobot(wx, wy, wr, wa, ws);
                }
                case "BeamRobot" -> {
                    double bx = Double.parseDouble(parts[1]);
                    double by = Double.parseDouble(parts[2]);
                    double br = Double.parseDouble(parts[3]);
                    double ba = Double.parseDouble(parts[4]);
                    double bs = Double.parseDouble(parts[5]);
                    return new BeamRobot(bx, by, br, ba, bs);
                }
                case "ObstacleRobot" -> {
                    double ox = Double.parseDouble(parts[1]);
                    double oy = Double.parseDouble(parts[2]);
                    double orad = Double.parseDouble(parts[3]);
                    double oa = Double.parseDouble(parts[4]);
                    double osize = Double.parseDouble(parts[5]);
                    int ohealth = Integer.parseInt(parts[6]);
                    return new ObstacleRobot(ox, oy, orad, osize, ohealth);
                }
                case "DevourerRobot" -> {
                    double dx = Double.parseDouble(parts[1]);
                    double dy = Double.parseDouble(parts[2]);
                    double dr = Double.parseDouble(parts[3]);
                    double da = Double.parseDouble(parts[4]);
                    return new DevourerRobot(dx, dy, dr, da);
                }
                default -> {
                    System.out.println("Unknown robot type: " + type);
                    return null;
                }
            }
        } catch (Exception e) {
            System.out.println("Error deserializing robot: " + line);
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Displays a simple alert dialog with a given type, title, and message.
     *
     * @param type    The type of the alert (e.g., INFORMATION, ERROR).
     * @param title   The title of the alert.
     * @param message The message to be displayed in the alert.
     */
    protected void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Main entry point for launching the application.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        Application.launch(args);  // Launch the JavaFX application
    }
}
