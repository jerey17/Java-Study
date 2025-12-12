package Robot;

import java.util.ArrayList;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RobotInterface extends Application {
    private AnimationTimer timer;
    MyCanvas mc;
    private VBox rtPane;
    private RobotArena ra;

    private void showAbout(){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("ABout");
        alert.setHeaderText(null);
        alert.setContentText("lyh's JavaFX Demonstrator");
        alert.showAndWait();

    }

    void setMouseEvent(Canvas canvas){

    }

    MenuBar setMeau(){
        MenuBar menuBar = new MenuBar();
        Menu mFile = new Menu("File");
        MenuItem mExit = new MenuItem("Exit");
        mExit.setOnAction(new EventHandler<ActionEvent>(){
            @Override
            public void handle(ActionEvent event) {

            }

            public void hanle(ActionEvent t){
                timer.stop();
                System.exit(0);
            }
        });
        mFile.getItems().addAll(mExit);
        Menu mHelp = new Menu("Help");
        MenuItem mAbout = new MenuItem("About");
        mAbout.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                showAbout();
            }
        });
        mHelp.getItems().addAll(mAbout);
        menuBar.getMenus().addAll(mFile,mHelp);
        return menuBar;
    }

    private HBox setButtons(){
        Button btnStart = new Button("Start");
        btnStart.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                timer.start();
            }
        });
        Button btnStop = new Button("Pause");
        btnStop.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                timer.stop();
            }
        });
        Button btnAddsr = new Button("SimpleRobot");
        btnAddsr.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                ra.addRobot();
                drawWorld();
            }
        });
        return new HBox(new Label("Run: "),btnStart,btnStop,new Label("Add: "),btnAddsr);

    }

    public void drawWorld(){
        mc.clearCanvas();
        ra.drawArena(mc);
    }

    @Override
    public void start(Stage primaryStage) throws Exception{
        primaryStage.setTitle("LYHs attempt at Moving Robots");
        BorderPane bp = new BorderPane();
        bp.setPadding(new Insets(10,20,10,20));

        bp.setTop(setMeau());
        Group root = new Group();
        Canvas canvas = new Canvas(400,500);
        root.getChildren().add(canvas);
        bp.setLeft(root);

        mc = new MyCanvas(canvas.getGraphicsContext2D(),400,500);
        //setMouseEvent(canvas);

        ra = new RobotArena(400,500);
        drawWorld();

        timer =  new AnimationTimer() {
            @Override
            public void handle(long currentNanoTime) {
                ra.checkRobots();
                ra.adjustRobots();

                drawWorld();

            }
        };

        rtPane = new VBox();
        rtPane.setAlignment(Pos.TOP_LEFT);
        rtPane.setPadding(new Insets(5,75,75,5));
        bp.setRight(rtPane);

        bp.setBottom(setButtons());
        Scene scene = new Scene(bp,700,600);
        bp.prefHeightProperty().bind(scene.heightProperty());
        bp.prefWidthProperty().bind(scene.widthProperty());

        primaryStage.setScene(scene);
        primaryStage.show();

    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}
