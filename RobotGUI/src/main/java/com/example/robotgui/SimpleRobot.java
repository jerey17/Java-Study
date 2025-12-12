package com.example.robotgui;


/**
 * A simple implementation of a robot that moves in a specified direction
 * with a given speed. This robot is able to be drawn on a canvas, check its
 * position within a robot arena, and adjust its position based on its speed.
 *
 * The robot has a speed property (`rspeed`) and can be initialized with a
 * position, radius, angle, and speed. The robot's movement is determined by
 * its speed and angle, and its drawing behavior includes showing a wheel and
 * a circle to represent the robot on the canvas.
 *
 * @author LiuYuhao
 */
public class SimpleRobot extends Robot {
    // The speed of the robot
    private double rspeed;

    /**
     * Constructor to initialize the SimpleRobot with a position, radius,
     * angle, and speed.
     *
     * @param x The initial x-coordinate of the robot.
     * @param y The initial y-coordinate of the robot.
     * @param r The radius of the robot.
     * @param a The initial angle of the robot (in degrees).
     * @param s The speed of the robot.
     */
    public SimpleRobot(double x, double y, double r, double a, double s) {
        super(x, y, r, a); // Call the parent (Robot) constructor to initialize position, radius, and angle
        this.rspeed = s;    // Set the robot's speed
    }

    /**
     * Constructor to initialize the SimpleRobot with a position, radius,
     * and angle. Speed is set to a default value of 0.
     *
     * @param x The initial x-coordinate of the robot.
     * @param y The initial y-coordinate of the robot.
     * @param r The radius of the robot.
     * @param a The initial angle of the robot (in degrees).
     */
    public SimpleRobot(double x, double y, double r, double a) {
        super(x, y, r, a); // Call the parent (Robot) constructor to initialize position, radius, and angle
    }

    /**
     * Returns the type of the robot as a string.
     *
     * @return A string representing the type of robot ("Simple Robot").
     */
    @Override
    protected String getStrType() {
        return "Simple Robot";
    }

    /**
     * Draws the robot on the canvas by calling the `drawCircle` method
     * from the parent class to draw a circle, and then drawing a wheel
     * to represent the robot's movement.
     *
     * @param mc The canvas (MyCanvas) on which to draw the robot.
     */
    @Override
    protected void drawRobot(MyCanvas mc) {
        drawCircle(mc); // Draw the robot's body as a circle
        mc.showWheel(this.x, this.y, this.rad, this.angle, 5); // Draw the wheel at the robot's position with its angle
    }

    /**
     * Checks the robot's angle in the arena and adjusts the angle if necessary.
     * The robot's angle is updated based on the arena's check logic.
     *
     * @param ra The robot arena (RobotArena) where the robot is placed.
     */
    @Override
    protected void checkRobot(RobotArena ra) {
        angle = ra.CheckRobotAngle(x, y, rad, angle, robotID); // Get the adjusted angle from the arena
    }

    /**
     * Adjusts the robot's position based on its speed and direction.
     * The robot moves forward according to its speed (`rspeed`) and angle.
     */
    @Override
    protected void adjustRobot() {
        calX(rspeed, angle); // Update the x-coordinate based on speed and angle
        calY(rspeed, angle); // Update the y-coordinate based on speed and angle
    }

    /**
     * Getter method for the robot's speed.
     *
     * @return The speed of the robot.
     */
    public double getSpeed() {
        return rspeed;
    }
}
