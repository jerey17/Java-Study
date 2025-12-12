package com.example.robotgui;

import java.util.Random;


/**
 * The ObstacleRobot represents a stationary robot that acts as an obstacle in the robot arena.
 * It has a square shape and a health attribute. When the obstacle robot takes damage,
 * its color changes randomly, and its health decreases.
 *
 * @author LiuYuhao
 */
public class ObstacleRobot extends Robot {
    private double size;    // The side length of the square obstacle robot
    private char col;       // The color of the obstacle robot (r, g, b, y, o)
    private int health;     // The health of the obstacle robot

    /**
     * Constructs an ObstacleRobot with specified position, size, and health.
     *
     * @param x The x-coordinate of the robot.
     * @param y The y-coordinate of the robot.
     * @param rad The radius of the robot's bounding circle.
     * @param size The size of the square obstacle (side length).
     * @param health The initial health of the robot.
     */
    public ObstacleRobot(double x, double y, double rad, double size, int health) {
        super(x, y, rad, 0); // Initialize parent class with zero angle, as the obstacle is stationary
        this.size = size;
        this.col = 'b'; // Initial color is blue
        this.health = health;
    }

    /**
     * Returns the type of the robot as a string.
     *
     * @return The string "Obstacle Robot".
     */
    @Override
    protected String getStrType() {
        return "Obstacle Robot";
    }

    /**
     * Draws the obstacle robot and its current health status on the canvas.
     *
     * @param mc The canvas (MyCanvas) to draw the obstacle robot.
     */
    @Override
    protected void drawRobot(MyCanvas mc) {
        mc.showObstacle(x, y, size, rad, col); // Draw the obstacle robot as a square
        mc.drawText("HP: " + health, x - size / 4, y + size / 2 + 10); // Display health below the robot
    }

    /**
     * Returns the size (side length) of the square obstacle robot.
     *
     * @return The size of the robot.
     */
    public double getSize() {
        return this.size;
    }

    /**
     * Returns the current health of the obstacle robot.
     *
     * @return The health of the robot.
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Reduces the health of the robot by 1 and changes its color randomly.
     */
    public void takeDamage() {
        if (health > 0) {
            health--; // Reduce health by 1
            randomizeColor(); // Change color when damage is taken
        }
    }

    /**
     * Randomly changes the color of the obstacle robot.
     * The robot can have one of the following colors: red, green, blue, yellow, or orange.
     */
    private void randomizeColor() {
        char[] colors = {'r', 'g', 'b', 'y', 'o'}; // Possible colors
        Random random = new Random();
        this.col = colors[random.nextInt(colors.length)];
    }

    /**
     * Checks if the obstacle robot is destroyed.
     *
     * @return True if the robot's health is zero or less, false otherwise.
     */
    public boolean isDestroyed() {
        return health <= 0;
    }

    /**
     * Sets a new position for the obstacle robot.
     * This method does not affect the robot's movement, as the obstacle is stationary.
     *
     * @param x The new x-coordinate of the robot.
     * @param y The new y-coordinate of the robot.
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * The obstacle robot does not move, so this method is overridden to do nothing.
     */
    @Override
    protected void adjustRobot() {
        // No movement for obstacle robot
    }

    /**
     * The obstacle robot does not require additional checks, so this method is overridden to do nothing.
     *
     * @param ra The robot arena.
     */
    @Override
    protected void checkRobot(RobotArena ra) {
        // No additional checks needed for obstacle robot
    }
}
