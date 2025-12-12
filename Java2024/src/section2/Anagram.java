package section2;

import javax.swing.*;

public class Anagram {
    private String[] str;
//    private String s1;
//    private String s2;

    Anagram(String input) {
        str = input.split(";");

//        s1 = str[0].toLowerCase();
//        s2 = str[1].toLowerCase();

    }

    public boolean isAnagram(String s1,String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        int[] count_num = new int[26]; //count the num of the charactor occur
        for(int i =0; i < s1.length(); i++ ){
            char c = Character.toLowerCase(s1.charAt(i));
            count_num[c - 'a']++;
        }
        for(int i = 0; i < s2.length(); i++){
            char c = Character.toLowerCase(s2.charAt(i));
            count_num[c - 'a']--;
        }

        for(int i = 0; i < count_num.length; i++){
            if(count_num[i] != 0){
                return false;
            }
        }
        return true;
    }

    public String toString(){
        if(isAnagram(str[0],str[1])){
            return str[0] + " and " + str[1] + " are anagrams";
        }
        else{
            return str[0] + " and " + str[1] + " are not anagrams";
        }
    }

    public static void main(String[] args) {
        String userIn = JOptionPane.showInputDialog(null, "Enter to string separated by ; >");
        Anagram ag = new Anagram(userIn);
        JOptionPane.showMessageDialog(null, ag.toString());
    }
}



