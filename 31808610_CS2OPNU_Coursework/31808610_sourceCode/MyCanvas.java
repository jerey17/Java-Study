package com.example.robotgui;

import javafx.scene.canvas.GraphicsContext;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;


/**
 * The MyCanvas class provides utility methods for drawing shapes, text, images, and other graphical elements.
 * This class is used to render a robot arena or environment using JavaFX.
 *
 * @author LiuYuhao
 */
public class MyCanvas {
    private int xCanvasSize = 512;  // Width of the canvas
    private int yCanvasSize = 512;  // Height of the canvas
    private GraphicsContext gc;     // GraphicsContext for drawing

    /**
     * Constructs a MyCanvas object with a given GraphicsContext and canvas size.
     *
     * @param g The GraphicsContext used for drawing.
     * @param xcs The width of the canvas.
     * @param ycs The height of the canvas.
     */
    public MyCanvas(GraphicsContext g, int xcs, int ycs) {
        gc = g;
        xCanvasSize = xcs;
        yCanvasSize = ycs;
    }

    /**
     * Getter method for the X (width) size of the canvas.
     *
     * @return The width of the canvas (xCanvasSize).
     */
    public int getXCanvasSize() {
        return xCanvasSize;  // Returns the width of the canvas.
    }

    /**
     * Getter method for the Y (height) size of the canvas.
     *
     * @return The height of the canvas (yCanvasSize).
     */
    public int getYCanvasSize() {
        return yCanvasSize;  // Returns the height of the canvas.
    }


    /**
     * Clears the entire canvas.
     */
    public void clearCanvas() {
        gc.clearRect(0, 0, xCanvasSize, yCanvasSize);
    }

    /**
     * Draws an image at the specified position and scale on the canvas.
     *
     * @param i The image to draw.
     * @param x The x-coordinate of the center of the image.
     * @param y The y-coordinate of the center of the image.
     * @param sz The size of the image (scale factor).
     */
    public void drawIt(Image i, double x, double y, double sz) {
        gc.drawImage(i, xCanvasSize * (x - sz / 2), yCanvasSize * (y - sz / 2), xCanvasSize * sz, yCanvasSize * sz);
    }

    /**
     * Draws a black boundary around the canvas.
     */
    public void drawBoundary() {
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
        gc.strokeRect(0, 0, xCanvasSize, yCanvasSize);
    }

    /**
     * Converts a character (color code) to a JavaFX Color.
     *
     * @param c The character representing a color.
     * @return The corresponding JavaFX color.
     */
    Color colFromChar(char c) {
        Color ans = Color.BLACK;
        switch (c) {
            case 'y': ans = Color.YELLOW; break;
            case 'w': ans = Color.WHITE; break;
            case 'r': ans = Color.RED; break;
            case 'g': ans = Color.GREEN; break;
            case 'b': ans = Color.BLUE; break;
            case 'o': ans = Color.ORANGE; break;
        }
        return ans;
    }

    /**
     * Sets the fill color for drawing.
     *
     * @param c The color to use for filling shapes.
     */
    public void setFillColour(Color c) {
        gc.setFill(c);
    }

    /**
     * Draws a filled circle at the specified position with the specified radius and color.
     *
     * @param x The x-coordinate of the center of the circle.
     * @param y The y-coordinate of the center of the circle.
     * @param rad The radius of the circle.
     * @param col The color of the circle (using character codes).
     */
    public void showCircle(double x, double y, double rad, char col) {
        setFillColour(colFromChar(col));
        gc.fillArc(x - rad, y - rad, rad * 2, rad * 2, 0, 360, ArcType.ROUND);
    }

    /**
     * Draws a filled circle using a specified color object.
     *
     * @param x The x-coordinate of the center.
     * @param y The y-coordinate of the center.
     * @param rad The radius of the circle.
     * @param col The fill color.
     */
    public void showColorCircle(double x, double y, double rad, Color col) {
        setFillColour(col);
        gc.fillArc(x - rad, y - rad, rad * 2, rad * 2, 0, 360, ArcType.ROUND);
    }

    /**
     * Draws a square obstacle with a circular boundary and a face.
     *
     * @param x The x-coordinate of the center of the obstacle.
     * @param y The y-coordinate of the center of the obstacle.
     * @param size The side length of the square obstacle.
     * @param rad The radius of the bounding circle.
     * @param col The color code for the obstacle.
     */
    public void showObstacle(double x, double y, double size, double rad, char col) {
        setFillColour(colFromChar(col));
        gc.fillRect(x - size / 2, y - size / 2, size, size);
        gc.setStroke(colFromChar(col));
        gc.setLineWidth(5);
        gc.strokeOval(x - rad, y - rad, 2 * rad, 2 * rad);
        drawFace(x, y, size);
    }

    /**
     * Draws a face (eyes and mouth) on an obstacle.
     *
     * @param x The x-coordinate of the center of the obstacle.
     * @param y The y-coordinate of the center of the obstacle.
     * @param size The size of the obstacle.
     */
    private void drawFace(double x, double y, double size) {
        // Drawing eyes and a mouth on the obstacle
        double eyeRadius = size / 10;
        double eyeOffsetX = size / 4;
        double eyeOffsetY = size / 4;

        double mouthWidth = size / 3;
        double mouthHeight = size / 10;

        gc.setFill(Color.BLACK);
        gc.fillOval(x - eyeOffsetX - eyeRadius, y - eyeOffsetY, 2 * eyeRadius, 2 * eyeRadius); // Left eye
        gc.fillOval(x + eyeOffsetX - eyeRadius, y - eyeOffsetY, 2 * eyeRadius, 2 * eyeRadius); // Right eye

        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
        gc.strokeArc(x - mouthWidth / 2, y, mouthWidth, mouthHeight, 0, -180, ArcType.OPEN); // Mouth
    }

    /**
     * Draws text at the specified position.
     *
     * @param text The text to draw.
     * @param x The x-coordinate to start drawing the text.
     * @param y The y-coordinate to start drawing the text.
     */
    public void drawText(String text, double x, double y) {
        gc.setFill(Color.BLACK);
        gc.fillText(text, x, y);
    }

    /**
     * Draws a wheel at a specified location with a given radius and rotation angle.
     *
     * @param x The x-coordinate of the wheel center.
     * @param y The y-coordinate of the wheel center.
     * @param rad The radius of the wheel.
     * @param angle The angle of rotation.
     * @param width The width of the wheel.
     */
    public void showWheel(double x, double y, double rad, double angle, double width) {
        gc.setLineWidth(width);
        gc.setStroke(Color.BLACK);

        double radius = rad;

        // First wheel cut-point (left side)
        double startX1 = x + radius * Math.cos(Math.toRadians(angle + 135));
        double startY1 = y + radius * Math.sin(Math.toRadians(angle + 135));
        double endX1 = x + radius * Math.cos(Math.toRadians(angle + 45));
        double endY1 = y + radius * Math.sin(Math.toRadians(angle + 45));

        // Draw the first wheel
        gc.strokeLine(startX1, startY1, endX1, endY1);

        // Second wheel cut-point (right side)
        double startX2 = x + radius * Math.cos(Math.toRadians(angle - 135));
        double startY2 = y + radius * Math.sin(Math.toRadians(angle - 135));
        double endX2 = x + radius * Math.cos(Math.toRadians(angle - 45));
        double endY2 = y + radius * Math.sin(Math.toRadians(angle - 45));

        // Draw the second wheel
        gc.strokeLine(startX2, startY2, endX2, endY2);
    }

    /**
     * Draws two whiskers extending from the robot's center at specified angles.
     *
     * @param x The x-coordinate of the robot's center.
     * @param y The y-coordinate of the robot's center.
     * @param rad The radius of the robot.
     * @param ang1 The main angle of the whiskers.
     * @param ang2 The angle offset for the whiskers.
     * @param whiskerLength The length of the whiskers.
     */
    public void showWhisker(double x, double y, double rad, double ang1, double ang2, double whiskerLength) {
        // Calculate the two whisker directions
        double angle1 = ang1 + ang2;
        double angle2 = ang1 - ang2;

        // Calculate whisker positions
        double whisker1XStart = x + rad * Math.cos(Math.toRadians(angle1));
        double whisker1YStart = y + rad * Math.sin(Math.toRadians(angle1));
        double whisker1XEnd = x + (rad + whiskerLength) * Math.cos(Math.toRadians(angle1));
        double whisker1YEnd = y + (rad + whiskerLength) * Math.sin(Math.toRadians(angle1));

        double whisker2XStart = x + rad * Math.cos(Math.toRadians(angle2));
        double whisker2YStart = y + rad * Math.sin(Math.toRadians(angle2));
        double whisker2XEnd = x + (rad + whiskerLength) * Math.cos(Math.toRadians(angle2));
        double whisker2YEnd = y + (rad + whiskerLength) * Math.sin(Math.toRadians(angle2));

        // Draw whiskers
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
        gc.strokeLine(whisker1XStart, whisker1YStart, whisker1XEnd, whisker1YEnd);
        gc.strokeLine(whisker2XStart, whisker2YStart, whisker2XEnd, whisker2YEnd);
    }

    /**
     * Draws a line between two points.
     *
     * @param x1 The x-coordinate of the first point.
     * @param y1 The y-coordinate of the first point.
     * @param x2 The x-coordinate of the second point.
     * @param y2 The y-coordinate of the second point.
     */
    public void showLine(double x1, double y1, double x2, double y2) {
        gc.setStroke(Color.GREEN);
        gc.setLineWidth(2);
        gc.strokeLine(x1, y1, x2, y2);
    }

    /**
     * Fills an arc (like a segment of a circle).
     *
     * @param x The x-coordinate of the top-left corner of the arc.
     * @param y The y-coordinate of the top-left corner of the arc.
     * @param width The width of the arc.
     * @param height The height of the arc.
     * @param startAngle The starting angle of the arc.
     * @param arcExtent The extent of the arc (angle it spans).
     */
    public void fillArc(double x, double y, double width, double height, double startAngle, double arcExtent) {
        gc.setFill(Color.GREEN);
        gc.fillArc(x, y, width, height, startAngle, arcExtent, ArcType.ROUND);
    }

    /**
     * Draws an arc.
     *
     * @param x The x-coordinate of the center of the arc.
     * @param y The y-coordinate of the center of the arc.
     * @param radius The radius of the arc.
     * @param startAngle The starting angle of the arc.
     * @param length The length of the arc.
     * @param antiAlias Whether to apply anti-aliasing.
     */
    public void drawArc(double x, double y, double radius, double startAngle, double length, boolean antiAlias) {
        gc.setFill(Color.WHITE);
        gc.fillArc(x - radius, y - radius, radius * 2, radius * 2, startAngle, length, ArcType.ROUND);
    }
}
