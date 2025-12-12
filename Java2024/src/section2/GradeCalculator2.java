package section2;

import javax.swing.*;

public class GradeCalculator2 {


    public static void main(String[] args) {
        GradeCalculator gc = new GradeCalculator();
        while (gc.getCredits() < 120) {
            String userIn = JOptionPane.showInputDialog
                    (null, "Enter string with module code mark credits ");
            gc.addGrade(userIn);
        }
        System.out.println(gc.toString());
    }
}





