package consoleVersion;

import java.util.Scanner;

import java.util.Scanner;

/**
 * The RobotInterface class provides an interactive console-based interface for managing
 * robots in a simulation. It allows users to add robots, move them, display their positions,
 * and save/load their state to/from a file.
 *
 * The user can also simulate the movement of robots multiple times in sequence.
 * @author LiuYuhao
 */
public class RobotInterface {

    private Scanner s;  // Scanner for user input
    private RobotArena myArena;  // The arena where robots exist and move
    private RobotCanvas rc;  // Canvas to visually represent the arena

    /**
     * Constructor for the RobotInterface class.
     * Initializes the scanner and creates a RobotArena based on user input.
     * Then enters the main loop, which listens for user commands.
     */
    public RobotInterface() {
        s = new Scanner(System.in);  // Initialize the scanner for input
        System.out.print("Enter Arena size and (initialize) robots (format: \"xmax ymax;x y DIR;x y DIR;...\"): ");
        String arenaInput = s.nextLine();  // Read arena input from user
        myArena = new RobotArena(arenaInput);  // Create the arena using the provided configuration

        char ch = ' ';

        // Main menu loop: keeps running until the user chooses to exit
        do {
            System.out.print("Enter (A)dd Robot, get (I)nformation, (D)isplay Robot, (M)ove Robot, simula(T)e to move Robots 10 times, (S)ave to file, (L)oad from file or e(X)it > ");
            ch = s.next().charAt(0);  // Read the user's input for the command
            s.nextLine();  // Clear the scanner buffer
            switch (ch) {
                case 'A':
                case 'a':
                    myArena.addRobot();  // Add a new robot to the arena
                    System.out.println("Add one robot successfully!");
                    break;
                case 'I':
                case 'i':
                    System.out.print(myArena.toString());  // Print the arena information (robots' positions and directions)
                    break;
                case 'M':
                case 'm':
                    myArena.moveAllRobot();  // Move all robots in the arena
                    doDisplay();  // Display the updated arena
                    break;
                case 'S':
                case 's':
                    saveRobotsToFile();  // Save the current robot state to a file
                    break;
                case 'D':
                case 'd':
                    doDisplay();  // Display the current state of the arena
                    break;
                case 'L':
                case 'l':
                    loadRobotsFromFile();  // Load robot data from a file
                    break;
                case 'x':
                    ch = 'X';  // Exit when 'X' is detected
                    System.out.println("Exit Robot Arena!");
                    break;
                case 't':
                case 'T':
                    simulate(10);  // Simulate robot movements for 10 steps
                    break;
            }
        } while (ch != 'X');  // Keep the loop running until the user chooses to exit

        s.close();  // Close the scanner once done
    }

    /**
     * Helper method to display the current state of the arena.
     * It creates a new canvas based on the arena's size, displays robots on it,
     * and then prints the canvas (which is the visual representation of the arena).
     */
    private void doDisplay() {
        rc = new RobotCanvas(myArena.getXSize(), myArena.getYSize());  // Create a new canvas based on the arena's size
        myArena.showRobots(rc);  // Display the robots on the canvas
        System.out.println(rc.toString());  // Print the canvas to the console
    }

    /**
     * Simulates the movement of robots in the arena for a specified number of steps.
     * After each move, the arena is displayed to show the updated robot positions.
     *
     * @param ntimes The number of simulation steps to run.
     */
    private void simulate(int ntimes) {
        for (int ct = 0; ct < ntimes; ct++) {
            myArena.moveAllRobot();  // Move all robots in the arena
            doDisplay();  // Display the arena after the move
            try {
                Thread.sleep(200);  // Pause for 200ms before the next move
            } catch (InterruptedException e) {
                e.printStackTrace();  // Handle interruption if any
            }
        }
    }

    /**
     * Saves the current state of the robots in the arena to a file.
     * The file includes the arena size and the current position and direction of each robot.
     */
    private void saveRobotsToFile() {
        TextFile tf = new TextFile("Robot data files", "txt");  // Create a TextFile object to handle file operations
        if (tf.createFile()) {  // Attempt to create the file
            tf.putNextLine(myArena.getXSize() + " " + myArena.getYSize());  // Write the arena size to the file
            // Write each robot's data (ID, position, and direction)
            for (Robot r : myArena.getRobots()) {
                tf.putNextLine(r.getId() + " " + r.getX() + " " + r.getY() + " " + r.getDirection());
            }
            tf.closeWriteFile();  // Close the file after writing
            System.out.println("Robots saved!");
        } else {
            System.out.println("Save cancelled.");  // If file creation fails
        }
    }

    /**
     * Loads robot data from a file and updates the arena accordingly.
     * The file should contain the arena size and robot data (ID, position, and direction).
     */
    private void loadRobotsFromFile() {
        TextFile tf = new TextFile("Robot data files", "txt");  // Create a TextFile object for reading the file
        if (tf.openFile()) {  // Attempt to open the file
            myArena.clearRobots();  // Clear the existing robots in the arena
            if (tf.getNextline()) {
                String[] arenaSize = tf.nextLine().split(" ");  // Read the arena size from the file
                myArena = new RobotArena(Integer.parseInt(arenaSize[0]), Integer.parseInt(arenaSize[1]));  // Create a new arena with the read size
            }
            // Read each robot's data and add it to the arena
            while (tf.getNextline()) {
                String[] robotData = tf.nextLine().split(" ");
                Robot r = new Robot(
                        Integer.parseInt(robotData[0]),
                        Integer.parseInt(robotData[1]),
                        Integer.parseInt(robotData[2]),
                        Direction.valueOf(robotData[3])  // Convert direction string to Direction enum
                );
                myArena.addRobot(r);
            }
            tf.closeFile();  // Close the file after reading
            System.out.println("Robots loaded!");
        } else {
            System.out.println("Load cancelled.");  // If file opening fails
        }
    }

    /**
     * The main method to start the RobotInterface application.
     * It initializes the interface and runs the main loop where the user can interact with the arena.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        RobotInterface r = new RobotInterface();  // Create and run the robot interface
    }
}

