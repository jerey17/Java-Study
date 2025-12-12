package com.example.robotgui;

import javafx.scene.paint.Color;

import java.util.ArrayList;

/**
 * DevourerRobot is a type of robot that can chase and "devour" other robots in the arena.
 * It grows in size and gains energy by devouring smaller robots or obstacles.
 * The robot has a visual mouth effect that opens and closes during its movement.
 *
 * @author LiuYuhao
 */
public class DevourerRobot extends Robot {
    private double maxSpeed = 5;         // Maximum speed
    private double minSpeed = 1;         // Minimum speed
    private double growthRate = 5;       // Growth rate of the radius after devouring
    private double maxRadius = 70;       // Maximum radius
    private double energy = 100;         // Initial energy
    private double energyConsumptionRate = 0.15; // Energy consumption rate per frame
    private Robot target = null;         // Current target to chase
    private ArrayList<Particle> particles = new ArrayList<>(); // List of particle effects
    private Color col;
    private double mouthOpenAngle = 45;  // Initial mouth opening angle
    private boolean mouthOpening = true; // Whether the mouth is currently opening
    private double mouthChangeSpeed = 1; // Speed at which the mouth opens/closes (lower value for slower opening/closing)

    /**
     * Constructor to initialize the DevourerRobot with position, radius, and angle.
     * It also sets the initial color based on energy.
     *
     * @param x The x-coordinate of the robot
     * @param y The y-coordinate of the robot
     * @param r The radius of the robot
     * @param a The angle of the robot
     */
    public DevourerRobot(double x, double y, double r, double a) {
        super(x, y, r, a);
        col = getEnergyBasedColor(); // Set the initial color based on energy
    }

    @Override
    protected String getStrType() {
        return "Devourer Robot"; // Return the robot type
    }

    /**
     * Draws the appearance of the robot including its color, mouth, wheels, and energy display.
     *
     * @param mc The MyCanvas object used to draw the robot on the canvas
     */
    @Override
    protected void drawRobot(MyCanvas mc) {
        // Draw particle effects
        drawParticles(mc);

        // Draw the robot's color
        mc.showColorCircle(x, y, rad, col);

        // Calculate the mouth opening angle (based on the movement direction)
        if (mouthOpening) {
            mouthOpenAngle += mouthChangeSpeed; // Open mouth
            if (mouthOpenAngle >= 60) mouthOpening = false; // Start closing when reaching the maximum angle
        } else {
            mouthOpenAngle -= mouthChangeSpeed; // Close mouth
            if (mouthOpenAngle <= 0) mouthOpening = true; // Start opening after fully closed
        }

        // Determine the start angle of the mouth based on the robot's movement direction (angle)
        double startAngle = (360 - angle - mouthOpenAngle / 2) % 360;

        // Draw the mouth arc
        if (mouthOpenAngle > 0) {
            mc.drawArc(x, y, rad, startAngle, mouthOpenAngle, false); // Draw mouth based on robot's direction
        }

        // Draw the wheels
        mc.showWheel(x, y, rad, angle, 10);

        // Display energy
        mc.drawText("Energy: " + (int) energy, x - rad, y - rad - 10);
    }

    /**
     * Checks the robot's status and handles interactions with the environment,
     * such as targeting other robots, collisions, boundary checks, and energy consumption.
     *
     * @param ra The RobotArena where the robot operates
     */
    @Override
    protected void checkRobot(RobotArena ra) {
        // Find the closest target to devour
        findClosestTarget(ra);

        // If there's a target, adjust the angle towards it
        if (target != null) {
            angle = Math.toDegrees(Math.atan2(target.getY() - y, target.getX() - x));
        }

        // Check for collisions with other robots
        for (Robot r : ra.getAllRobots()) {
            if (r != this && hitting(r)) {
                // If colliding with a smaller robot or an obstacle, devour it
                if (r instanceof ObstacleRobot || r.getRad() < this.rad) {
                    ra.getLogger().accept("DevourerRobot devoured a target at (" + r.getX() + ", " + r.getY() + ")!");
                    ra.removeRobot(r);
                    target = null; // Clear current target
                    grow();        // Grow in size and change color
                    gainEnergy(50); // Increase energy
                    createParticles(r.getX(), r.getY()); // Create devouring particle effect
                }
            }
        }

        // Boundary check to prevent the robot from going out of bounds
        if (x < rad || x > ra.getXSize() - rad) angle = 180 - angle;
        if (y < rad || y > ra.getYSize() - rad) angle = -angle;

        // Check if energy is depleted
        if (energy <= 0) {
            System.out.println("DevourerRobot ran out of energy and died!");
            ra.removeRobot(this); // Remove the robot if energy is depleted
        }
    }

    /**
     * Adjusts the robot's position and energy, and updates its appearance.
     */
    @Override
    protected void adjustRobot() {
        // Calculate speed based on current radius (dynamic speed)
        double currentSpeed = maxSpeed - (maxSpeed - minSpeed) * (rad / maxRadius);
        currentSpeed = Math.max(minSpeed, currentSpeed); // Ensure speed doesn't go below minimum speed

        // Consume energy
        energy -= energyConsumptionRate;

        // Move based on speed and angle
        calX(currentSpeed, angle);
        calY(currentSpeed, angle);

        // Update color based on remaining energy
        col = getEnergyBasedColor();

        // Update particle effects
        updateParticles();
    }

    /**
     * Returns a color based on the robot's energy.
     * High energy = dark red, low energy = light red.
     *
     * @return The color based on energy
     */
    private Color getEnergyBasedColor() {
        double energyRatio = Math.min(1.0, energy / 100.0); // Clamp energy ratio between 0 and 1
        int redValue = 255; // Fixed red component
        int greenValue = (int) (255 - 180 * energyRatio);
        int blueValue = (int) (255 - 180 * energyRatio);
        return Color.rgb(redValue, greenValue, blueValue); // Return color based on energy level
    }

    /**
     * Grows the robot by increasing its radius.
     * The radius will not exceed the maximum radius.
     */
    private void grow() {
        if (rad < maxRadius) {
            rad += growthRate; // Increase radius
        }
    }

    /**
     * Increases the robot's energy by a specified amount.
     *
     * @param amount The amount of energy to increase
     */
    private void gainEnergy(double amount) {
        energy += amount;
        System.out.println("Energy increased by " + amount + ", current energy: " + energy);
    }

    /**
     * Finds the closest target robot to devour.
     * The target must be either an obstacle or a smaller robot.
     *
     * @param ra The RobotArena where the robot operates
     */
    private void findClosestTarget(RobotArena ra) {
        double closestDistance = Double.MAX_VALUE;
        target = null; // Reset target

        // Loop through all robots in the arena to find the closest valid target
        for (Robot r : ra.getAllRobots()) {
            if (r != this && (r instanceof ObstacleRobot || r.getRad() < this.rad)) {
                double distance = Math.sqrt(Math.pow(r.getX() - x, 2) + Math.pow(r.getY() - y, 2));
                if (distance < closestDistance) {
                    closestDistance = distance;
                    target = r; // Update target to the closest one
                }
            }
        }
    }

    /**
     * Creates a set of particle effects at the position where a target was devoured.
     *
     * @param x The x-coordinate of the devouring event
     * @param y The y-coordinate of the devouring event
     */
    private void createParticles(double x, double y) {
        for (int i = 0; i < 30; i++) { // Create 30 particles
            double angle = Math.random() * 360; // Random angle
            double speed = 2 + Math.random() * 3; // Random speed
            double lifetime = 30 + Math.random() * 20; // Random lifetime
            Color color = Color.BLACK; // Particle color
            particles.add(new Particle(x, y, angle, speed, lifetime, color));
        }
    }

    /**
     * Draws the particle effects on the canvas.
     *
     * @param mc The MyCanvas object used to draw the particles
     */
    private void drawParticles(MyCanvas mc) {
        for (Particle p : particles) {
            mc.showColorCircle(p.x, p.y, 2, Color.BLACK); // Draw each particle as a small circle
        }
    }

    /**
     * Updates the particle effects by removing expired particles.
     */
    private void updateParticles() {
        particles.removeIf(p -> !p.update()); // Remove expired particles
    }

    // Inner Particle class representing a single particle for the particle effects
    private class Particle {
        double x, y;        // Particle position
        double angle;       // Particle movement direction
        double speed;       // Particle speed
        double lifetime;    // Remaining lifetime of the particle
        Color color;        // Particle color

        /**
         * Constructor to initialize a particle with position, direction, speed, lifetime, and color.
         *
         * @param x The x-coordinate of the particle
         * @param y The y-coordinate of the particle
         * @param angle The direction in which the particle is moving
         * @param speed The speed at which the particle moves
         * @param lifetime The lifespan of the particle
         * @param color The color of the particle
         */
        Particle(double x, double y, double angle, double speed, double lifetime, Color color) {
            this.x = x;
            this.y = y;
            this.angle = angle;
            this.speed = speed;
            this.lifetime = lifetime;
            this.color = color;
        }

        /**
         * Updates the particle's position and reduces its lifetime.
         *
         * @return True if the particle is still alive (lifetime > 0), false otherwise
         */
        boolean update() {
            x += speed * Math.cos(Math.toRadians(angle));
            y += speed * Math.sin(Math.toRadians(angle));
            lifetime--; // Decrease lifetime
            return lifetime > 0; // Return whether the particle is still alive
        }
    }
}
