package com.example.robotgui;

import javafx.scene.paint.Color;

import java.util.function.Consumer;
import java.util.ArrayList;


/**
 * This class represents the robot arena where all robots interact.
 * It provides methods for adding robots, checking their states,
 * adjusting their positions, and detecting collisions.
 *
 * @author LiuYuhao
 */
public class RobotArena {
    double xSize, ySize;                          // The size of the arena in the x and y directions.
    private final ArrayList<Robot> allRobots;           // List of all robots in the arena.
    private final Consumer<String> logger;              // logger record

    /**
     * Constructs an arena with the specified size.
     * Initializes the arena with a set of robots at predefined positions.
     *
     * @param xS The size of the arena in the x direction.
     * @param yS The size of the arena in the y direction.
     */
    RobotArena(double xS, double yS,Consumer<String> logger) {
        xSize = xS;
        ySize = yS;
        allRobots = new ArrayList<Robot>();       // Initialize the list of robots.
        this.logger = logger;

        // Adding a few robots with predefined positions
        allRobots.add(new SimpleRobot(xS/2 - 150, yS/2 - 150, 15, 120, 3));
        allRobots.add(new WhiskerRobot(xS/2 + 100, yS/2 + 100, 15, 135, 3));
        allRobots.add(new WhiskerRobot(xS/2 + 150, yS/2 - 100, 15, 35, 3));
        allRobots.add(new ObstacleRobot(xSize/2 + 200, ySize/2 + 250, 54, 80, 10));
        allRobots.add(new ObstacleRobot(xSize/2 - 300, ySize/2 + 50, 54, 80, 10));
        allRobots.add(new ObstacleRobot(xSize/2 + 400, ySize/2 - 100, 54, 80, 10));
    }

    /**
     * Returns the size of the arena in the x direction.
     *
     * @return The x-direction size of the arena.
     */
    public double getXSize() {
        return xSize;
    }

    /**
     * Returns the size of the arena in the y direction.
     *
     * @return The y-direction size of the arena.
     */
    public double getYSize() {
        return ySize;
    }

    /**
     * Adds a SimpleRobot to the arena at a predefined position.
     */
    public void addSimpleRobot() {
        allRobots.add(new SimpleRobot(xSize / 2 + 130, ySize / 2 + 20, 13, 45, 3));
        if (logger != null) {
            logger.accept("SimpleRobot added to the arena.");
        }
    }

    /**
     * Adds a WhiskerRobot to the arena at a predefined position.
     */
    public void addWhiskerRobot() {
        allRobots.add(new WhiskerRobot(xSize / 2 + 100, ySize / 2, 15, 75, 3));
        if (logger != null) {
            logger.accept("WhiskerRobot added to the arena.");
        }
    }

    /**
     * Adds a BeamRobot to the arena at a predefined position.
     */
    public void addBeamRobot() {
        allRobots.add(new BeamRobot(xSize / 2 + 100, ySize / 2, 18, 15, 3));
        if (logger != null) {
            logger.accept("BeamRobot added to the arena.");
        }
    }

    /**
     * Adds an ObstacleRobot to the arena at a predefined position.
     */
    public void addObstacle() {
        allRobots.add(new ObstacleRobot(xSize / 2 + 50, ySize / 2 + 50, 54, 80, 10));
        if (logger != null) {
            logger.accept("ObstacleRobot added to the arena.");
        }
    }

    /**
     * Adds a DevourerRobot to the arena at a predefined position.
     */
    public void addDevourerRobot() {
        allRobots.add(new DevourerRobot(40, 40, 20, 45));
        if (logger != null) {
            logger.accept("DevourerRobot added to the arena.");
        }
    }

    /**
     * Returns a list of all robots currently in the arena.
     *
     * @return A list of all robots.
     */
    public ArrayList<Robot> getAllRobots() {
        return this.allRobots;
    }

    /**
     * Draws all the robots in the arena onto the given canvas.
     *
     * @param mc The canvas on which the robots will be drawn.
     * @param selectedRobot Mouse event, the robot will be chosen when click it
     */
    public void drawArena(MyCanvas mc, Robot selectedRobot) {
        for (Robot r : allRobots) {
            if (r == selectedRobot) {
                mc.showColorCircle(r.getX(), r.getY(), r.getRad(), Color.YELLOW); // Highlight selected robot in red
            } else {
                r.drawRobot(mc); // Draw other robots normally
            }
        }
    }

    /**
     * Checks the state of all robots in the arena. This includes checking for boundary collisions,
     * detecting interactions between robots, and updating their behaviors.
     */
    public void checkRobots() {
        for (Robot r : allRobots) {
            r.checkRobot(this);  // Check the state of each robot.
        }
    }

    /**
     * Removes the specified robot from the arena.
     *
     * @param robot The robot to be removed.
     */
    public void removeRobot(Robot robot) {
        allRobots.remove(robot);
        if (logger != null) {
            logger.accept(robot.getStrType() + " removed from the arena.");
        }
    }

    /**
     * Returns the (logger) of the arena.
     *
     * @return logger
     */
    public Consumer<String> getLogger(){
        return logger;
    }

    /**
     * Adjusts the position of all robots, moving any robots that are currently moving.
     */
    public void adjustRobots() {
        for (Robot r : allRobots) {
            r.adjustRobot();  // Adjust the position of each robot.
        }
    }

    /**
     * Returns a list of descriptions for all robots in the arena.
     *
     * @return A list of string descriptions for each robot.
     */
    public ArrayList<String> describeAll() {
        ArrayList<String> ans = new ArrayList<String>();  // Initialize the list of descriptions.
        for (Robot r : allRobots) {
            ans.add(r.toString());  // Add the description of each robot.
        }
        return ans;  // Return the list of descriptions.
    }

    /**
     * Checks and adjusts the angle of a robot based on its current position, movement,
     * and any collisions with the arena boundaries or other robots.
     *
     * @param x The x-coordinate of the robot.
     * @param y The y-coordinate of the robot.
     * @param rad The radius of the robot.
     * @param ang The current angle of the robot.
     * @param notID The ID of the robot that is not being checked (to avoid self-collision).
     * @return The adjusted angle of the robot.
     */
    public double CheckRobotAngle(double x, double y, double rad, double ang, int notID) {
        double ans = ang;

        // Check for boundary collisions and adjust the angle accordingly.
        if (x < rad || x > xSize - rad) ans = 180 - ans;
        if (y < rad || y > ySize - rad) ans = -ans;

        // Check for collisions with other robots.
        for (Robot r : allRobots) {
            if (r.getID() != notID && r.hitting(x, y, rad)) {
                ans = 180 * Math.atan2(y - r.getY(), x - r.getX()) / Math.PI;
            }

            // If the robot is an obstacle, handle collision and damage.
            if (r.getID() != notID && r.hitting(x, y, rad) && r instanceof ObstacleRobot) {
                ((ObstacleRobot) r).takeDamage();
                System.out.println("ObstacleRobot hit by SimpleRobot! HP: " + ((ObstacleRobot) r).getHealth());

                // If the obstacle robot is destroyed, remove it from the arena.
                if (((ObstacleRobot) r).isDestroyed()) {
                    System.out.println("ObstacleRobot destroyed!");
                    removeRobot(r);
                    break;  // Exit the loop since the obstacle robot is destroyed.
                }
            }
        }

        return ans;
    }

    /**
     * Returns the ObstacleRobot at the specified mouse coordinates if there is one.
     *
     * @param mouseX The x-coordinate of the mouse click.
     * @param mouseY The y-coordinate of the mouse click.
     * @return The ObstacleRobot at the mouse coordinates, or null if no obstacle is found.
     */
    public ObstacleRobot getObstacleRobotAt(double mouseX, double mouseY) {
        for (Robot robot : allRobots) {
            if (robot instanceof ObstacleRobot obstacle) {

                // Check if the mouse click is within the bounds of the obstacle robot.
                double left = obstacle.getX() - obstacle.getSize() / 2;
                double right = obstacle.getX() + obstacle.getSize() / 2;
                double top = obstacle.getY() - obstacle.getSize() / 2;
                double bottom = obstacle.getY() + obstacle.getSize() / 2;

                if (mouseX >= left && mouseX <= right && mouseY >= top && mouseY <= bottom) {
                    return obstacle;  // Return the selected obstacle robot.
                }
            }
        }
        return null;  // Return null if no obstacle robot is found at the mouse coordinates.
    }

    /**
     * Finds and returns the robot located at a specific position based on mouse click coordinates.
     * <p>
     * This method checks each robot in the arena to determine if the given mouse coordinates
     * are within the radius of any robot. If a robot is found, it is returned; otherwise, the method
     * returns null.
     *
     * @param mouseX The x-coordinate of the mouse click.
     * @param mouseY The y-coordinate of the mouse click.
     * @return The robot located at the specified mouse position, or null if no robot is found.
     */
    public Robot getRobotAt(double mouseX, double mouseY) {
        for (Robot robot : allRobots) {
            // Check if the mouse click is within the radius of a robot
            if (Math.hypot(robot.getX() - mouseX, robot.getY() - mouseY) <= robot.getRad()) {
                return robot; // Return the robot if found
            }
        }
        return null; // Return null if no robot is found at the mouse position
    }
}

