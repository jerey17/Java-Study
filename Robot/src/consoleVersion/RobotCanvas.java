package consoleVersion;

/**
 * The RobotCanvas class represents a 2D canvas that can display a grid of characters
 * with padding around the edges. It allows adding robots to specific locations and
 * visualizing the arena by converting it into a string representation.
 * @author LiuYuhao
 */
public class RobotCanvas {
    private int xSize, ySize;  // Dimensions of the canvas (width and height)
    private char[][] displayChars;  // 2D array to hold characters for the canvas

    /**
     * Constructor for the RobotCanvas class.
     * Initializes the canvas with specified width (x) and height (y), adding borders and padding.
     * The canvas will have dimensions (x+2) by (y+2) to accommodate the border.
     *
     * @param x The width of the canvas (without border).
     * @param y The height of the canvas (without border).
     */
    public RobotCanvas(int x, int y) {
        xSize = x + 2;  // Add 2 for the border (one on each side)
        ySize = y + 2;  // Add 2 for the border (one on each side)
        displayChars = new char[xSize][ySize];  // Create a new 2D array for the canvas
        padChar(' ', '#');  // Call padChar to initialize the canvas with borders
    }

    /**
     * Private helper method to pad the canvas with border characters and a custom number
     * in the top-left corner.
     *
     * This method fills the canvas with a border character (`bchar`) and sets the
     * interior characters to the padding character (`pchar`). It also prints a custom number
     * in the top-left corner of the canvas.
     *
     * @param pchar The character to be used for padding the inner area of the canvas.
     * @param bchar The character to be used for the border.
     */
    private void padChar(char pchar, char bchar) {
        // Loop through the canvas and set characters based on position (border or interior)
        for (int i = 0; i < xSize; i++) {
            for (int j = 0; j < ySize; j++) {
                if (i > 0 && i < xSize - 1 && j > 0 && j < ySize - 1) {
                    displayChars[i][j] = pchar;  // Set padding character for inner area
                } else {
                    displayChars[i][j] = bchar;  // Set border character
                }
            }
        }

        // Custom number to be printed in the top-left corner of the canvas
        String customNumber = "31808610";
        int startIndex = (xSize - 2 - customNumber.length()) / 2;  // Calculate starting index to center the number
        for (int i = 0; i < customNumber.length(); i++) {
            displayChars[startIndex + i + 1][0] = customNumber.charAt(i);  // Place each digit in the corner
        }
    }

    /**
     * Displays a character at a specific (x, y) position on the canvas.
     *
     * @param x The x-coordinate (column) on the canvas where the character should be placed.
     * @param y The y-coordinate (row) on the canvas where the character should be placed.
     * @param ch The character to be displayed at the specified position.
     */
    public void showIt(int x, int y, char ch) {
        displayChars[x + 1][y + 1] = ch;  // Adjust coordinates for border and set the character
    }

    /**
     * Converts the canvas (2D array of characters) to a string representation for easy display.
     * The resulting string can be printed to the console to show the current state of the canvas.
     *
     * @return A string representation of the entire canvas, including borders and inner content.
     */
    public String toString() {
        String ans = "";  // Initialize an empty string to build the canvas
        for (int yct = 0; yct < ySize; yct++) {  // Loop through each row
            for (int xct = 0; xct < xSize; xct++) {  // Loop through each column in the row
                ans += displayChars[xct][yct];  // Append the character at this position to the string
            }
            ans += '\n';  // Add a new line at the end of each row
        }
        return ans;  // Return the complete string representation of the canvas
    }
}
