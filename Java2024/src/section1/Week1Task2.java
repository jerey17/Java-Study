package section1;

import javax.swing.*;

public class Week1Task2 {
    public static void main(String[]  args){
        String aString = JOptionPane.showInputDialog(null,"Enter a string");
        int num = 0;
        for(int i = 0;i < aString.length();i++){
            if(aString.charAt(i) == 's' || aString.charAt(i) == 'S'){
                num++;
            }
        }

        JOptionPane.showMessageDialog(null,"The number of s's in " + aString + " is " + num );
        System.out.println(num);
    }
}
