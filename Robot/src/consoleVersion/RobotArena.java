package consoleVersion;


import java.util.ArrayList;
import java.util.Random;

/**
 * The RobotArena class represents a virtual arena in which robots can move and interact.
 * It handles the creation of robots, their movement, and their display within the arena.
 *
 * The arena is defined by its dimensions (xmax, ymax) and holds a collection of robots.
 * @author LiuYuhao
 */
public class RobotArena {
    private int xmax, ymax;  // The dimensions of the arena (width and height)
    private Robot r;  // A reference to a single robot (used for initialization)
    private ArrayList<Robot> manyRobots;  // List to hold all robots in the arena
    private Random random;  // Random number generator for random robot placement

    /**
     * Constructor to initialize the arena with specified dimensions.
     *
     * @param xp The width of the arena (x-axis).
     * @param yp The height of the arena (y-axis).
     */
    public RobotArena(int xp, int yp) {
        xmax = xp;
        ymax = yp;
        manyRobots = new ArrayList<>();
        random = new Random();
    }

    /**
     * Constructor to initialize the arena with a configuration string.
     * This string specifies the arena size and the initial position and direction of a robot.
     *
     * @param s The configuration string, which should include the arena size and initial robot position.
     */
    public RobotArena(String s) {
        StringSplitter ss = new StringSplitter(s, ";");
        StringSplitter sbp = new StringSplitter(ss.getNth(0, "5 10"), " ");
        random = new Random();
        manyRobots = new ArrayList<>();
        xmax = sbp.getNthInt(0, 5);  // Default to width 5 if not specified
        ymax = sbp.getNthInt(1, 8);  // Default to height 8 if not specified
        r = new Robot(ss.getNth(1, "2 5 NORTH"));
        manyRobots.add(r);
    }

    /**
     * Returns the width of the arena.
     *
     * @return The width of the arena.
     */
    public int getXSize() {
        return xmax;
    }

    /**
     * Returns the height of the arena.
     *
     * @return The height of the arena.
     */
    public int getYSize() {
        return ymax;
    }

    /**
     * Displays the arena. This method doesn't do anything as it's a placeholder for possible future implementation.
     */
    public void showArena() {
        // Placeholder for future implementation if needed
    }

    /**
     * Returns the list of all robots currently in the arena.
     *
     * @return A list of robots.
     */
    public ArrayList<Robot> getRobots() {
        return manyRobots;  // Return the list of robots
    }

    /**
     * Clears all robots from the arena.
     */
    public void clearRobots() {
        manyRobots.clear();  // Removes all robots from the arena
    }

    /**
     * Adds a robot to the arena.
     *
     * @param r The robot to be added to the arena.
     */
    public void addRobot(Robot r) {
        manyRobots.add(r);  // Adds the specified robot to the list
    }

    /**
     * Checks if a robot can move to a specified (x, y) position.
     * The position must be within the bounds of the arena and not occupied by another robot.
     *
     * @param x The x-coordinate to check.
     * @param y The y-coordinate to check.
     * @return true if the robot can move to the specified position; false otherwise.
     */
    public boolean canMoveHere(int x, int y) {
        if (x < 0 || x >= xmax || y < 0 || y >= ymax) {
            return false;  // Position is out of bounds
        }

        for (Robot r : manyRobots) {
            if (r.isHere(x, y)) {
                return false;  // Position is already occupied by another robot
            }
        }
        return true;  // Position is valid
    }

    /**
     * Returns the robot at a specific (x, y) position, or null if no robot is at that position.
     *
     * @param x The x-coordinate to check.
     * @param y The y-coordinate to check.
     * @return The robot at the specified position, or null if there is no robot at that position.
     */
    public Robot getRobotAt(int x, int y) {
        for (Robot r : manyRobots) {
            if (r.isHere(x, y)) {
                return r;  // Return the robot at the specified position
            }
        }
        return null;  // No robot found at the position
    }

    /**
     * Adds a new robot to the arena at a random position with a random direction.
     * The robot is placed only if the position is not already occupied by another robot.
     */
    public void addRobot() {
        int x, y;
        Direction dir;
        do {
            x = random.nextInt(xmax);  // Random x-coordinate
            y = random.nextInt(ymax);  // Random y-coordinate
            dir = Direction.randomDirection();  // Random direction
        } while (getRobotAt(x, y) != null);  // Ensure the position is empty

        manyRobots.add(new Robot(x, y, dir));  // Add the new robot to the arena
    }

    /**
     * Moves all robots in the arena according to their respective directions.
     */
    public void moveAllRobot() {
        for (Robot r : manyRobots) {
            r.tryToMove(this);  // Move each robot
        }
    }

    /**
     * Displays all robots in the arena using a RobotCanvas object. The robots are displayed
     * at their current positions on the canvas.
     *
     * @param rc The RobotCanvas object used to display the robots.
     */
    public void showRobots(RobotCanvas rc) {
        for (Robot r : manyRobots) {
            r.displayRobot(rc);  // Display each robot on the canvas
        }
    }

    /**
     * Returns a string representation of the arena, listing all robots and their positions.
     *
     * @return A string describing the arena and its robots.
     */
    public String toString() {
        StringBuilder res = new StringBuilder();
        for (Robot r : manyRobots) {
            res.append(r.toString()).append("\n");  // Append each robot's details
        }
        return res.toString();  // Return the concatenated string
    }

    /**
     * Main method to test the functionality of the RobotArena class.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        RobotArena ra = new RobotArena("20 12;0 0 WEST");
        ra.addRobot();
        ra.addRobot();
        ra.addRobot();
        System.out.println(ra.toString());  // Print the current state of the arena
        ra.moveAllRobot();  // Move all robots
        System.out.println(ra.toString());  // Print the updated state of the arena
    }
}