package consoleVersion;

import java.util.Random;

/**
 * Enum representing the four cardinal directions: NORTH, EAST, SOUTH, and WEST.
 * Provides methods for rotating to the next direction and generating a random direction.
 * @author LiuYuhao
 */
public enum Direction {
    NORTH, EAST, SOUTH, WEST;

    /**
     * Returns the next direction in the sequence (NORTH -> EAST -> SOUTH -> WEST -> NORTH).
     *
     * @return The next direction in the sequence.
     */
    public Direction next() {
        // Get the next direction in the enum, wrapping around at the end.
        return values()[(this.ordinal() + 1) % values().length];
    }

    /**
     * Returns a random direction.
     * This method generates a random direction from the four possible directions.
     *
     * @return A random direction (NORTH, EAST, SOUTH, or WEST).
     */
    public static Direction randomDirection() {
        Random random = new Random();
        // Pick a random direction from the available directions.
        return Direction.values()[random.nextInt(Direction.values().length)];
    }
}