package consoleVersion;

import java.util.Random;

/**
 * The Robot class represents a robot in a robot arena.
 * Each robot has a position (x, y), a unique ID, and a direction it is facing.
 * The robot can move within the arena, and it may change its direction if it encounters an obstacle.
 * @author LiuYuhao
 */
public class Robot {
    private int x, y;  // The x and y coordinates of the robot in the arena
    private int robotid;  // Unique ID for each robot
    private static int robotCount = 0;  // Static counter to generate unique IDs for robots
    private Direction direction;  // The direction the robot is facing (NORTH, SOUTH, EAST, WEST)
    private Random random;  // Random number generator for movement and direction changes

    /**
     * Constructor to initialize the robot with a specified position and direction.
     *
     * @param bx The x-coordinate of the robot.
     * @param by The y-coordinate of the robot.
     * @param direct The direction the robot is facing.
     */
    public Robot(int bx, int by, Direction direct) {
        x = bx;
        y = by;
        robotid = robotCount++;  // Assign a unique ID to the robot
        direction = direct;
        random = new Random();
    }

    /**
     * Constructor to initialize the robot from a configuration string.
     * The string should contain the position (x, y) and direction of the robot.
     *
     * @param s The configuration string (e.g., "5 5 WEST").
     */
    public Robot(String s) {
        this(0, 0, Direction.NORTH);  // Default to position (0, 0) and direction NORTH
        StringSplitter ss = new StringSplitter(s, " ");
        setXY(ss.getNthInt(0, 5), ss.getNthInt(1, 8));  // Set the position based on the string
        String dirStr = ss.getNth(2, "NORTH");  // Set the direction based on the string
        direction = Direction.valueOf(dirStr.toUpperCase());
        random = new Random();
    }

    /**
     * Constructor to initialize the robot with a specific ID, position, and direction.
     *
     * @param id The robot's ID.
     * @param xs The x-coordinate of the robot.
     * @param ys The y-coordinate of the robot.
     * @param dir The direction the robot is facing.
     */
    public Robot(int id, int xs, int ys, Direction dir) {
        robotid = id;
        x = xs;
        y = ys;
        direction = dir;
    }

    /**
     * Returns the x-coordinate of the robot.
     *
     * @return The x-coordinate of the robot.
     */
    public int getX() {
        return x;
    }

    /**
     * Returns the y-coordinate of the robot.
     *
     * @return The y-coordinate of the robot.
     */
    public int getY() {
        return y;
    }

    /**
     * Setter method to update the robot's position.
     *
     * @param nx The new x-coordinate of the robot.
     * @param ny The new y-coordinate of the robot.
     */
    public void setXY(int nx, int ny) {
        x = nx;
        y = ny;
    }

    /**
     * Returns the unique ID of the robot.
     *
     * @return The ID of the robot.
     */
    public int getId() {
        return robotid;
    }

    /**
     * Returns a string representation of the robot's position and direction.
     *
     * @return A string describing the robot's ID, position, and direction.
     */
    public String toString() {
        return "Robot " + robotid + " at " + x + ", " + y + " towards " + direction;
    }

    /**
     * Returns the direction the robot is facing.
     *
     * @return The direction of the robot.
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Checks if the robot is at the specified position (sx, sy).
     *
     * @param sx The x-coordinate to check.
     * @param sy The y-coordinate to check.
     * @return true if the robot is at the specified position, false otherwise.
     */
    public boolean isHere(int sx, int sy) {
        return x == sx && y == sy;
    }

    /**
     * Tries to move the robot based on its current direction.
     * If the robot can move to the new position, it updates its position.
     * If the move is not valid (due to an obstacle or out of bounds), the robot changes direction.
     *
     * @param arena The robot arena where the robot is trying to move.
     */
    public void tryToMove(RobotArena arena) {
        direction = this.getDirection();  // Get the robot's current direction

        // Calculate the new position based on the current direction
        int newX = this.getX(), newY = this.getY();
        switch (direction) {
            case NORTH:
                newY -= 1;  // Move north (up)
                break;
            case SOUTH:
                newY += 1;  // Move south (down)
                break;
            case EAST:
                newX += 1;  // Move east (right)
                break;
            case WEST:
                newX -= 1;  // Move west (left)
                break;
        }

        // Check if the robot can move to the new position
        if (arena.canMoveHere(newX, newY)) {
            this.setXY(newX, newY);  // Move the robot if valid
        } else {
            // If not valid, change direction to the next one in the sequence
            direction = direction.next();
        }
    }

    /**
     * Displays the robot on the provided RobotCanvas.
     * The robot is displayed at its current position using the character 'R'.
     *
     * @param rc The RobotCanvas on which the robot is to be displayed.
     */
    public void displayRobot(RobotCanvas rc) {
        rc.showIt(x, y, 'R');  // Display the robot at its current position
    }

    /**
     * Main method for testing the Robot class.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        Robot rb = new Robot("5 5 WEST");
        System.out.println(rb.toString());  // Print the robot's details
    }
}
