package com.example.robotgui;

/**
 * This class represents a line in a 2D space and provides various methods to perform operations
 * such as finding the intersection of two lines, calculating the distance from a point to a line,
 * and checking if a point lies on the line.
 *
 * The line is defined by two points (x1, y1) and (x2, y2).
 *
 * @author shsmchlr
 */
public class Line {
    private double[] coords;  // Coordinates of the line (x1, y1, x2, y2)
    private double[] xy;      // Holds a point (x, y) for various calculations
    private double gradient;  // Gradient of the line (m in y = mx + c)
    private double offset;    // Offset of the line (c in y = mx + c)

    /**
     * Constructs a basic horizontal line from (0, 0) to (1, 0).
     */
    Line() {
        this(0, 0, 1, 0);
    }

    /**
     * Constructs a line from (x1, y1) to (x2, y2).
     *
     * @param x1 x-coordinate of the first point
     * @param y1 y-coordinate of the first point
     * @param x2 x-coordinate of the second point
     * @param y2 y-coordinate of the second point
     */
    Line(double x1, double y1, double x2, double y2) {
        coords = new double[] {x1, y1, x2, y2};  // Store the end points in coords
        xy = new double[] {x1, y1};               // Initialize xy to one point
    }

    /**
     * Constructs a line from an array of coordinates: [x1, y1, x2, y2].
     *
     * @param cs Array of coordinates, where cs[0] is x1, cs[1] is y1,
     *           cs[2] is x2, and cs[3] is y2.
     */
    Line(double[] cs) {
        this(cs[0], cs[1], cs[2], cs[3]);
    }

    /**
     * Constructs a line from an array of integer coordinates: [x1, y1, x2, y2].
     *
     * @param cs Array of coordinates, where cs[0] is x1, cs[1] is y1,
     *           cs[2] is x2, and cs[3] is y2.
     */
    Line(int[] cs) {
        this(cs[0], cs[1], cs[2], cs[3]);
    }

    /**
     * Calculates the Euclidean distance between two points (x1, y1) and (x2, y2).
     *
     * @param x1 x-coordinate of the first point
     * @param y1 y-coordinate of the first point
     * @param x2 x-coordinate of the second point
     * @param y2 y-coordinate of the second point
     * @return the distance between the two points
     */
    static double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
    }

    /**
     * Calculates the length of the line.
     *
     * @return the length of the line
     */
    public double lineLength() {
        return distance(coords[0], coords[1], coords[2], coords[3]);
    }

    /**
     * Returns the coordinates of the point used in calculations.
     *
     * @return an array containing the x and y coordinates of a point [x, y]
     */
    public double[] getXY() {
        return xy;
    }

    /**
     * Returns the calculated gradient (m) of the line in the equation y = mx + c.
     *
     * @return the gradient of the line
     */
    public double getGradient() {
        return gradient;
    }

    /**
     * Returns the calculated offset (c) of the line in the equation y = mx + c.
     *
     * @return the offset of the line
     */
    public double getOffset() {
        return offset;
    }

    /**
     * Calculates the gradient and offset of the line. Assumes the line is not vertical.
     */
    private void calcGradOff() {
        gradient = (coords[3] - coords[1]) / (coords[2] - coords[0]);
        offset = coords[3] - gradient * coords[2];
    }

    /**
     * Calculates the y-coordinate of a point on the line, given the x-coordinate.
     * Uses the pre-calculated gradient and offset.
     *
     * @param x the x-coordinate of the point
     * @return the corresponding y-coordinate on the line
     */
    public double calcY(double x) {
        return Math.round(gradient * x + offset);
    }

    /**
     * Tests if the line is vertical (i.e., if the x-coordinates of both points are the same).
     *
     * @return true if the line is vertical, false otherwise
     */
    private boolean isVertical() {
        return coords[2] == coords[0];
    }

    /**
     * Tests if the value v is between v1 and v2 (inclusive).
     *
     * @param v the value to test
     * @param v1 one boundary value
     * @param v2 the other boundary value
     * @return true if v is between v1 and v2, false otherwise
     */
    private boolean isBetween(double v, double v1, double v2) {
        return (v1 > v2) ? v >= v2 && v <= v1 : v >= v1 && v <= v2;
    }

    /**
     * Checks if the point (xyp[0], xyp[1]) is on the line, i.e., between its start and end coordinates.
     *
     * @param xyp an array containing the x and y coordinates of the point [x, y]
     * @return true if the point is on the line, false otherwise
     */
    public boolean isOnLine(double[] xyp) {
        return isBetween(xyp[0], coords[0], coords[2]) && isBetween(xyp[1], coords[1], coords[3]);
    }

    /**
     * Finds the intersection point of the line with another line.
     * If an intersection exists, the coordinates of the intersection point are stored in xy.
     *
     * @param otherLine the other line to check for intersection
     * @return true if the lines intersect, false otherwise
     */
    public boolean findintersection(Line otherLine) {
        boolean isOne = true;

        if (isVertical()) {  // If the current line is vertical
            if (otherLine.isVertical()) {
                isOne = false;  // Two vertical lines don't intersect
            } else {
                xy[0] = coords[0];  // Set intersection x as the x of the vertical line
                otherLine.calcGradOff();  // Calculate gradient and offset of the other line
                xy[1] = otherLine.calcY(coords[0]);  // Calculate y of the intersection
            }
        } else {
            calcGradOff();  // Calculate gradient and offset for the current line

            if (otherLine.isVertical()) {
                xy = otherLine.getXY();  // Use the other line's x-coordinate for intersection
                xy[1] = calcY(xy[0]);  // Calculate y using this line's equation
            } else {
                otherLine.calcGradOff();  // Calculate gradient and offset for the other line
                double ograd = otherLine.getGradient();

                if (Math.abs(ograd - gradient) < 1.0e-5) {
                    isOne = false;  // Lines are parallel and do not intersect
                } else {
                    // Calculate the intersection point
                    xy[0] = Math.round((otherLine.getOffset() - offset) / (gradient - ograd));
                    xy[1] = otherLine.calcY(xy[0]);
                }
            }
        }

        if (isOne) {
            // Check if the intersection point is on both lines
            isOne = isOnLine(xy) && otherLine.isOnLine(xy);
        }
        return isOne;
    }

    /**
     * Calculates the distance between the intersection point of this line and the other line.
     *
     * @param otherLine the other line to calculate the distance from
     * @return the distance from the intersection point to the start point of this line
     */
    public double distintersection(Line otherLine) {
        double ans = 100000000;  // Default large value
        if (findintersection(otherLine)) {
            ans = distance(xy[0], xy[1], coords[0], coords[1]);  // Distance from intersection to this line's start
        }
        return ans;
    }

    /**
     * Calculates the shortest distance from a point (x, y) to the line.
     *
     * @param x the x-coordinate of the point
     * @param y the y-coordinate of the point
     * @return the shortest distance from the point to the line
     */
    public double distanceFrom(double x, double y) {
        double sdist, sdist2;

        if (coords[0] == coords[2]) {  // Vertical line case
            xy[0] = coords[0];  // Intersection is at x of the line
            xy[1] = y;           // Intersection is at the y coordinate of the point
        } else if (coords[1] == coords[3]) {  // Horizontal line case
            xy[0] = x;           // Intersection is at x of the point
            xy[1] = coords[1];   // Intersection is at y of the line
        } else {
            calcGradOff();  // Calculate gradient and offset of the line
            double offset2 = y + x / gradient;  // Offset of the perpendicular line
            xy[0] = Math.round((offset2 - offset) / (gradient + 1.0 / gradient));
            xy[1] = Math.round((offset + offset2 * gradient * gradient) / (gradient * gradient + 1.0));
        }

        // Check if the perpendicular intersection is on the line
        if (isOnLine(xy)) {
            sdist = distance(x, y, xy[0], xy[1]);  // Distance to the intersection
        } else {
            // Otherwise, calculate distance to the closest endpoint
            sdist = distance(x, y, coords[0], coords[1]);
            sdist2 = distance(x, y, coords[2], coords[3]);
            if (sdist2 < sdist) sdist = sdist2;  // Choose the shorter distance
        }
        return sdist;
    }

    /**
     * Returns the x-coordinate of the first point of the line.
     *
     * @return the x-coordinate of the first point
     */
    public double getX1() {
        return coords[0];
    }

    /**
     * Returns the y-coordinate of the first point of the line.
     *
     * @return the y-coordinate of the first point
     */
    public double getY1() {
        return coords[1];
    }

    /**
     * Returns the x-coordinate of the second point of the line.
     *
     * @return the x-coordinate of the second point
     */
    public double getX2() {
        return coords[2];
    }

    /**
     * Returns the y-coordinate of the second point of the line.
     *
     * @return the y-coordinate of the second point
     */
    public double getY2() {
        return coords[3];
    }
}
