package com.example.robotgui;

import java.util.ArrayList;

/**
 * A robot that has whiskers to detect obstacles and other robots.
 * The robot can move, detect walls, and other robots using its whiskers.
 * It also has a special method to adjust its movement when hitting an obstacle or robot.
 *
 * The whiskers are represented as lines extending at a certain angle from the robot's body.
 * The robot's position and speed can be adjusted, and it reacts when an obstacle is detected.
 *
 * @author LiuYuhao
 */
public class WhiskerRobot extends SimpleRobot {
    private double whiskerLength = 20;  // Length of the whiskers in units
    private double speed = 10;          // Speed of the robot
    private double whiskerAngle = 22.5; // Angle between the robot's body and whiskers

    /**
     * Constructor to initialize the WhiskerRobot with position, radius, angle, and speed.
     *
     * @param x The initial x-coordinate of the robot.
     * @param y The initial y-coordinate of the robot.
     * @param r The radius of the robot.
     * @param a The initial angle of the robot (in degrees).
     * @param s The speed of the robot.
     */
    public WhiskerRobot(double x, double y, double r, double a, double s) {
        super(x, y, r, a);  // Call parent constructor to initialize position, radius, and angle
        speed = s;           // Set the robot's speed
    }

    /**
     * Returns the type of the robot as a string.
     *
     * @return A string representing the type of robot ("Whisker Robot").
     */
    @Override
    protected String getStrType() {
        return "Whisker Robot";
    }

    /**
     * Draws the robot on the canvas by first drawing the circle for the robot's body
     * and then drawing the whiskers extending from the robot's body.
     *
     * @param mc The canvas (MyCanvas) on which to draw the robot.
     */
    @Override
    protected void drawRobot(MyCanvas mc) {
        super.drawRobot(mc); // Call the parent method to draw the robot's body and wheel
        mc.showWhisker(this.x, this.y, this.rad, this.angle, this.whiskerAngle, this.whiskerLength); // Draw whiskers
    }

    /**
     * Adjusts the robot's position based on its speed and angle.
     * The robot moves forward according to its speed and angle.
     */
    @Override
    protected void adjustRobot() {
        calX(speed, angle); // Adjust the x-coordinate based on speed and angle
        calY(speed, angle); // Adjust the y-coordinate based on speed and angle
    }

    /**
     * Returns the length of the robot's whiskers.
     *
     * @return The length of the whiskers.
     */
    protected double getWhiskerLength() {
        return whiskerLength;
    }

    /**
     * Calculates the positions of the two whiskers based on the robot's angle and whisker length.
     * Each whisker is represented as a line extending at an angle from the robot's body.
     *
     * @return An ArrayList containing the two whisker lines.
     */
    protected ArrayList<Line> getWhiskerLine() {
        // Calculate the coordinates for the right whisker
        double rx1 = this.x + rad * Math.cos(Math.toRadians(angle + whiskerAngle));
        double ry1 = this.y + rad * Math.sin(Math.toRadians(angle + whiskerAngle));
        double rx2 = this.x + (rad + whiskerLength) * Math.cos(Math.toRadians(angle + whiskerAngle));
        double ry2 = this.y + (rad + whiskerLength) * Math.sin(Math.toRadians(angle + whiskerAngle));

        // Calculate the coordinates for the left whisker
        double lx1 = this.x + rad * Math.cos(Math.toRadians(angle - whiskerAngle));
        double ly1 = this.y + rad * Math.sin(Math.toRadians(angle - whiskerAngle));
        double lx2 = this.x + (rad + whiskerLength) * Math.cos(Math.toRadians(angle - whiskerAngle));
        double ly2 = this.y + (rad + whiskerLength) * Math.sin(Math.toRadians(angle - whiskerAngle));

        // Create Line objects representing the whiskers
        Line rightWhisker = new Line(rx1, ry1, rx2, ry2);
        Line leftWhisker = new Line(lx1, ly1, lx2, ly2);

        // Return the whisker lines in an ArrayList
        ArrayList<Line> whiskerLines = new ArrayList<>();
        whiskerLines.add(rightWhisker);
        whiskerLines.add(leftWhisker);

        return whiskerLines;
    }

    /**
     * Checks if either of the whiskers of the robot intersects with the given wall.
     *
     * @param wall The line representing the wall.
     * @return True if either of the whiskers hits the wall, false otherwise.
     */
    protected boolean hitting(Line wall) {
        ArrayList<Line> whiskerLines = getWhiskerLine(); // Get the whisker lines

        // Check if the right whisker hits the wall
        if (whiskerLines.get(0).findintersection(wall)) {
            return true;
        }

        // Check if the left whisker hits the wall
        if (whiskerLines.get(1).findintersection(wall)) {
            return true;
        }

        return false; // No hit detected
    }

    /**
     * Checks if either of the whiskers of the robot is in contact with another robot.
     * The distance from the whisker lines to the other robot's position is calculated,
     * and a collision is detected if the distance is less than or equal to the robot's radius.
     *
     * @param oRobot The other robot to check for collision.
     * @return True if either whisker hits the other robot, false otherwise.
     */
    public boolean hitting(Robot oRobot) {
        Line leftWhisker = getWhiskerLine().get(1);
        Line rightWhisker = getWhiskerLine().get(0);

        // Check if the right whisker hits the other robot
        double distanceToRobotRight = rightWhisker.distanceFrom(oRobot.getX(), oRobot.getY());
        if (distanceToRobotRight <= oRobot.getRad()) {
            return true;  // Right whisker hit detected
        }

        // Check if the left whisker hits the other robot
        double distanceToRobotLeft = leftWhisker.distanceFrom(oRobot.getX(), oRobot.getY());
        return distanceToRobotLeft <= oRobot.getRad();  // Left whisker hit detected
    }

    /**
     * Returns the speed of the robot.
     *
     * @return The speed of the robot.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Checks the robot's surroundings for collisions with walls or other robots.
     * If a collision with a wall or another robot is detected, the robot's angle is adjusted.
     *
     * @param ra The robot arena containing the walls and other robots.
     */
    @Override
    protected void checkRobot(RobotArena ra) {
        ArrayList<Line> walls = new ArrayList<>();
        walls.add(new Line(0, 0, ra.getXSize(), 0));  // Top wall
        walls.add(new Line(ra.getXSize(), 0, ra.getXSize(), ra.getYSize())); // Right wall
        walls.add(new Line(ra.getXSize(), ra.getYSize(), 0, ra.getYSize())); // Bottom wall
        walls.add(new Line(0, ra.getYSize(), 0, 0)); // Left wall

        // Check if the robot hits any wall
        for (Line wall : walls) {
            if (hitting(wall)) {
                if (wall.getX1() == wall.getX2()) {
                    this.angle = 180 - angle; // If the robot hits a vertical wall, reverse its direction
                } else if (wall.getY1() == wall.getY2()) {
                    this.angle = -angle; // If the robot hits a horizontal wall, invert its angle
                }
            }
            for (Robot other : ra.getAllRobots()) {
                if (other.getID() != this.robotID && hitting(other)) {
                    this.angle = 180 * Math.atan2(y - other.getY(), x - other.getX()) / Math.PI; // Adjust angle if another robot is hit
                }
            }
        }

        // Check if the robot hits another robot
//        for (Robot other : ra.getAllRobots()) {
//            if (other.getID() != this.robotID && hitting(other)) {
//                this.angle = 180 * Math.atan2(y - other.getY(), x - other.getX()) / Math.PI; // Adjust angle if another robot is hit
//            }
//        }
    }
}
