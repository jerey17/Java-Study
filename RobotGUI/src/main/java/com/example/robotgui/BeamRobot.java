package com.example.robotgui;

import javafx.scene.paint.Color;

import java.security.AlgorithmParameterGenerator;
import java.util.ArrayList;

import java.util.ArrayList;

/**
 * A robot equipped with a beam that can detect obstacles and other robots.
 * The robot's beam is represented as a series of lines originating from the robot's position.
 * The robot can move forward at a specified speed, track the closest target, and adjust its angle
 * when its beam hits a wall or another robot.
 *
 * @author LiuYuhao
 */
public class BeamRobot extends SimpleRobot {
    private double beamAngle = 60;   // Angle of the beam's spread in degrees
    private double beamLength = 30;  // Length of the beam in units
    private double Bspeed = 4;      // Speed of the robot

    /**
     * Constructor to initialize the BeamRobot with position, radius, angle, and speed.
     *
     * @param x The initial x-coordinate of the robot.
     * @param y The initial y-coordinate of the robot.
     * @param r The radius of the robot.
     * @param a The initial angle of the robot (in degrees).
     * @param s The speed of the robot.
     */
    public BeamRobot(double x, double y, double r, double a, double s) {
        super(x, y, r, a);
        this.Bspeed = s;
    }

    /**
     * Constructor to initialize the BeamRobot with additional parameters for beam angle and length.
     *
     * @param x The initial x-coordinate of the robot.
     * @param y The initial y-coordinate of the robot.
     * @param r The radius of the robot.
     * @param a The initial angle of the robot (in degrees).
     * @param s The speed of the robot.
     * @param ba The beam angle (in degrees).
     * @param l The beam length.
     */
    public BeamRobot(double x, double y, double r, double a, double s, double ba, double l) {
        super(x, y, r, a, s);
        this.beamAngle = ba;
        this.beamLength = l;
    }

    /**
     * Returns the angle of the robot's beam.
     *
     * @return The beam's angle in degrees.
     */
    public double getBeamAngle() {
        return beamAngle;
    }

    /**
     * Returns the length of the robot's beam.
     *
     * @return The beam's length.
     */
    public double getBeamLength() {
        return beamLength;
    }

    /**
     * Returns the speed of the robot.
     *
     * @return The speed of the robot.
     */
    public double getBspeed() {
        return Bspeed;
    }

    /**
     * Returns the type of robot as a string.
     *
     * @return The string "Beam Robot".
     */
    @Override
    protected String getStrType() {
        return "Beam Robot";
    }

    /**
     * Calculates the beam lines based on the robot's position, angle, and beam properties.
     * The beam is represented as a central line and two lines at the specified beam angle.
     *
     * @return An ArrayList of Line objects representing the beam.
     */
    private ArrayList<Line> getBeamLines() {
        ArrayList<Line> beamLines = new ArrayList<>();

        // Calculate the starting points for the central beam line
        double beam1XStart = this.x + rad * Math.cos(Math.toRadians(angle));
        double beam1YStart = this.y + rad * Math.sin(Math.toRadians(angle));

        // Calculate the endpoint of the central beam
        double beam1XEnd = beam1XStart + beamLength * Math.cos(Math.toRadians(angle));
        double beam1YEnd = beam1YStart + beamLength * Math.sin(Math.toRadians(angle));

        // Calculate the endpoints of the left and right beams at the specified beam angle
        double leftLineEndX = beam1XStart + beamLength * Math.cos(Math.toRadians(angle + beamAngle));
        double leftLineEndY = beam1YStart + beamLength * Math.sin(Math.toRadians(angle + beamAngle));

        double rightLineEndX = beam1XStart + beamLength * Math.cos(Math.toRadians(angle - beamAngle));
        double rightLineEndY = beam1YStart + beamLength * Math.sin(Math.toRadians(angle - beamAngle));

        // Add the calculated beam lines to the list
        beamLines.add(new Line(beam1XStart, beam1YStart, beam1XEnd, beam1YEnd));
        beamLines.add(new Line(beam1XStart, beam1YStart, rightLineEndX, rightLineEndY));
        beamLines.add(new Line(beam1XStart, beam1YStart, leftLineEndX, leftLineEndY));
        beamLines.add(new Line(beam1XEnd, beam1YEnd, rightLineEndX, rightLineEndY));
        beamLines.add(new Line(beam1XEnd, beam1YEnd, leftLineEndX, leftLineEndY));

        return beamLines;
    }

    /**
     * Adjusts the robot's position based on its speed and direction.
     * Moves the robot forward by a distance determined by its speed and current angle.
     */
    @Override
    protected void adjustRobot() {
        calX(Bspeed, angle); // Adjust x-coordinate based on speed and angle
        calY(Bspeed, angle); // Adjust y-coordinate based on speed and angle
    }

    /**
     * Checks if any of the beam lines intersect with walls or other robots in the arena.
     * This method will return true if a collision with a wall or robot is detected.
     *
     * @param ra The robot arena containing walls and other robots.
     * @return True if the beam hits a wall or another robot, false otherwise.
     */
    private boolean beamHitting(RobotArena ra) {
        ArrayList<Line> beamLines = getBeamLines();
        ArrayList<Line> walls = new ArrayList<>();

        // Define the walls of the arena
        walls.add(new Line(0, 0, ra.getXSize(), 0)); // Top wall
        walls.add(new Line(ra.getXSize(), 0, ra.getXSize(), ra.getYSize())); // Right wall
        walls.add(new Line(ra.getXSize(), ra.getYSize(), 0, ra.getYSize())); // Bottom wall
        walls.add(new Line(0, ra.getYSize(), 0, 0)); // Left wall

        // Check if any beam line intersects with any wall
        for (Line beam : beamLines) {
            for (Line wall : walls) {
                if (beam.findintersection(wall)) {
                    return true; // Beam collides with wall
                }
            }
        }

        // Check if any beam line intersects with other robots
        for (Robot other : ra.getAllRobots()) {
            if (other != this) {
                for (Line beam : beamLines) {
                    if (beam.distanceFrom(other.getX(), other.getY()) <= other.getRad()) {
                        return true; // Beam detects another robot
                    }
                }
            }
        }

        return false; // No collision detected
    }

    /**
     * Adjusts the robot's angle based on beam detection and target tracking.
     * The robot changes its direction if its beam detects an obstacle.
     *
     * @param ra The robot arena containing the walls and other robots.
     */
    @Override
    protected void checkRobot(RobotArena ra) {
        trackTarget(ra); // Track the closest target robot

        // If the beam detects a collision, change the robot's angle
        if (beamHitting(ra)) {
            this.angle = (this.angle + 90) % 360; // Change direction after collision
        }
    }

    /**
     * Draws the robot and its beam on the canvas.
     * The beam is represented as an arc and several lines.
     *
     * @param mc The canvas (MyCanvas) on which to draw the robot.
     */
    @Override
    protected void drawRobot(MyCanvas mc) {
        super.drawRobot(mc); // Call the parent method to draw the robot's body

        // Calculate the starting point for the beam
        double beamCenterX = this.x + rad * Math.cos(Math.toRadians(angle));
        double beamCenterY = this.y + rad * Math.sin(Math.toRadians(angle));

        // Calculate the bounding box for the arc (beam area)
        double arcX = beamCenterX - beamLength;
        double arcY = beamCenterY - beamLength;
        double arcDiameter = 2 * beamLength;

        // Calculate the starting angle and extent for the arc
        double startAngle = (360 - angle - beamAngle) % 360;
        double arcExtent = 2 * beamAngle;

        // Draw the arc representing the beam's center
        mc.fillArc(arcX, arcY, arcDiameter, arcDiameter, startAngle, arcExtent);

        // Draw the lines representing the beam
        ArrayList<Line> beamLines = getBeamLines();
        for (Line beam : beamLines) {
            mc.showLine(beam.getX1(), beam.getY1(), beam.getX2(), beam.getY2());
        }
    }

    /**
     * Finds the closest robot to the BeamRobot within the arena.
     * Excludes other BeamRobots and the robot itself from the search.
     *
     * @param ra The robot arena.
     * @return The closest robot to the BeamRobot.
     */
    private Robot findClosestTarget(RobotArena ra) {
        Robot closestTarget = null;
        double minDistance = Double.MAX_VALUE;

        for (Robot r : ra.getAllRobots()) {
            if (r != this && !(r instanceof BeamRobot)) { // Exclude itself and other BeamRobots
                double distance = Math.sqrt(Math.pow(r.getX() - x, 2) + Math.pow(r.getY() - y, 2));
                if (distance < minDistance) {
                    minDistance = distance;
                    closestTarget = r;
                }
            }
        }

        return closestTarget;
    }

    /**
     * Tracks the closest target robot and adjusts the BeamRobot's angle towards it.
     *
     * @param ra The robot arena.
     */
    private void trackTarget(RobotArena ra) {
        Robot target = findClosestTarget(ra);
        if (target != null) {
            // Adjust the robot's angle towards the target
            angle = Math.toDegrees(Math.atan2(target.getY() - y, target.getX() - x));
        }
    }
}
