package section1;

import javax.swing.*;

public class Week1Task3 {
    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog(null, "Enter your full name");
        String initials = "";
        char initials1 = name.charAt(0);
        int index = name.indexOf(' ');
        char initials2 = name.charAt(index+1);
        initials = "" + initials1 + initials2;
        JOptionPane.showMessageDialog(null, "Your initials are " + initials);
    }
}
