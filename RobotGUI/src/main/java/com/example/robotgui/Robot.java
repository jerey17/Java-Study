package com.example.robotgui;

/**
 * Abstract class representing a robot.
 * The robot has properties such as position, radius, angle, and a unique ID.
 * This class provides basic functionalities such as moving, checking collisions,
 * and drawing the robot on a canvas.
 * Subclasses must define specific robot behavior (e.g., movement, drawing).
 *
 * @author LiuYuhao
 */
public abstract class Robot {
    /**
     * x-coordinate of the robot's position.
     */
    protected double x;

    /**
     * y-coordinate of the robot's position.
     */
    protected double y;

    /**
     * Radius of the robot, defining its size or area of effect.
     */
    protected double rad;

    /**
     * Color of the robot, represented as a character (e.g., 'R' for red, 'G' for green).
     */
    protected char col;

    /**
     * Static variable to keep track of the robot count for generating unique IDs.
     */
    static int robotCounter = 0;

    /**
     * Unique identifier for each robot.
     */
    protected int robotID;

    /**
     * Direction angle of the robot (in degrees, typically in the range of 0 to 360).
     */
    protected double angle;

    /**
     * Constructor to initialize the robot's position, radius, and angle.
     * Each robot is assigned a unique ID.
     *
     * @param ix Initial x-coordinate of the robot.
     * @param iy Initial y-coordinate of the robot.
     * @param ir Initial radius of the robot.
     * @param a Initial angle of the robot.
     */
    Robot(double ix, double iy, double ir, double a){
        x = ix;
        y = iy;
        rad = ir;
        angle = a;
        robotID = robotCounter++; // Unique ID for each robot
        col = 'r'; // Default color (red)
    }

    /**
     * Getter method for the x-coordinate of the robot.
     *
     * @return x-coordinate of the robot.
     */
    public double getX(){
        return x;
    }

    /**
     * Getter method for the y-coordinate of the robot.
     *
     * @return y-coordinate of the robot.
     */
    public double getY(){
        return y;
    }

    /**
     * Getter method for the radius of the robot.
     *
     * @return radius of the robot.
     */
    public double getRad(){
        return rad;
    }

    /**
     * Setter method to update the robot's position.
     *
     * @param nx New x-coordinate of the robot.
     * @param ny New y-coordinate of the robot.
     */
    public void setXY(double nx, double ny){
        x = nx;
        y = ny;
    }

    /**
     * Getter method for the unique robot ID.
     *
     * @return robot ID.
     */
    public int getID(){
        return robotID;
    }

    /**
     * Abstract method to return a string representation of the robot's type.
     * This must be implemented by subclasses to specify the robot's type.
     *
     * @return String representation of the robot's type.
     */
    protected abstract String getStrType();

    /**
     * Override of the toString method to return a string representing the robot's type and position.
     *
     * @return A string representing the robot's type, ID, and position.
     */
    public String toString(){
        return getStrType() + getID() + " at " + Math.round(x) + ", " + Math.round(y);
    }

    /**
     * Method to draw the robot as a circle on the canvas.
     *
     * @param mc The canvas (MyCanvas) on which to draw the robot.
     */
    protected void drawCircle(MyCanvas mc){
        mc.showCircle(x, y, rad, col);
    }

    /**
     * Abstract method to draw the robot on the canvas.
     * This method must be implemented by subclasses to define specific robot drawing behavior.
     *
     * @param mc The canvas (MyCanvas) on which to draw the robot.
     */
    protected abstract void drawRobot(MyCanvas mc);

    /**
     * Method to update the x-coordinate of the robot based on its speed and direction.
     *
     * @param s Speed of movement.
     * @param a Angle of movement in degrees.
     */
    protected void calX(double s, double a){
        double radAngle = a * Math.PI / 180; // Convert angle to radians
        x += s * Math.cos(radAngle); // Update x-coordinate
    }

    /**
     * Method to update the y-coordinate of the robot based on its speed and direction.
     *
     * @param s Speed of movement.
     * @param a Angle of movement in degrees.
     */
    protected void calY(double s, double a){
        double radAngle = a * Math.PI / 180; // Convert angle to radians
        y += s * Math.sin(radAngle); // Update y-coordinate
    }

    /**
     * Abstract method to check the robot's state or interact with the arena.
     * This method should be implemented by subclasses to define specific behavior.
     *
     * @param ra The robot arena (RobotArena) in which the robot is placed.
     */
    protected abstract void checkRobot(RobotArena ra);

    /**
     * Abstract method to adjust the robot's state or position.
     * This method should be implemented by subclasses to define specific behavior.
     */
    protected abstract void adjustRobot();

    /**
     * Method to check if the robot is colliding with another object (e.g., an obstacle or another robot).
     *
     * @param ox x-coordinate of the object to check for collision.
     * @param oy y-coordinate of the object to check for collision.
     * @param or radius of the object to check for collision.
     * @return true if the robot is colliding with the object, false otherwise.
     */
    protected boolean hitting(double ox, double oy, double or){
        return (ox - x) * (ox - x) + (oy - y) * (oy - y) < (or + rad) * (or + rad);
    }

    /**
     * Method to check if the robot is colliding with another robot.
     *
     * @param oRobot The other robot to check for collision.
     * @return true if the robot is colliding with the other robot, false otherwise.
     */
    protected boolean hitting(Robot oRobot) {
        return hitting(oRobot.getX(), oRobot.getY(), oRobot.getRad());
    }
}
