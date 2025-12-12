package section2;

import javax.swing.JOptionPane;

public class SmallestDifference {

    private int[] numbers;
    private int smallestValue = Integer.MAX_VALUE;
    private int first_index = 0;
    // you may want more private variables

    /**
     * create class :
     * @param instr	- string with series of numbers separated by space
     */
    SmallestDifference (String instr) {
        StringSplitter S = new StringSplitter (instr, " ");
        numbers = S.getIntegers();
    }
    /**
     * method to search through array of integers and find two pairs of adjacent numbers
     * which are closest in value; note the difference and where in array
     */
    public void findSmallest() {
        for(int i = 0;i<numbers.length-1;i++){
            int diff = Math.abs(numbers[i] - numbers[i+1]);

            if(diff < smallestValue){
                smallestValue = diff;
                first_index = i;
            }
        }


    }
    /**
     * return as string the result of analysis
     */
    public String toString() {
        return "Smallest difference is " + smallestValue + " at index "+ first_index;		// you extend this
    }

    public static void main(String[] args) {
        String userIn = JOptionPane.showInputDialog(null, "Enter series of numbers separated by space > ");
        SmallestDifference sd = new SmallestDifference(userIn);
        sd.findSmallest();
        JOptionPane.showMessageDialog(null, sd.toString());

    }

}