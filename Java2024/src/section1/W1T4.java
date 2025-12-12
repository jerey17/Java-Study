package section1;

import javax.swing.JOptionPane;

public class W1T4 {

    static int countNames (String names) {
        int ans = 1;
        if(names.length() == 0){
            ans = 0;
        }
        // write code here to count number of names .. look for spaces
        for(int i = 0;i<names.length();i++){
            if(names.charAt(i) == ' '){
                ans = ans + 1;
            }

        }
        return ans;
    }

    static String nextName(String names, int sFrom) {
        // write code to find the position in names of the next space after position sFrom
        // or if no space the end of the string
        // return string from names[sFrom] to names[sTo]
        int sTo = names.indexOf(' ', sFrom);
        if(sTo == -1){
            return names.substring(sFrom);
        }else{
            return names.substring(sFrom,sTo);
        }

    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        String names = JOptionPane.showInputDialog(null, "Enter a series of names > ");
        int numPeople = countNames(names);
        System.out.println("Number of names is "+numPeople);

        String[] allNames = new String[numPeople];
        int searchFrom = 0;
        for (int idx = 0; idx < numPeople; idx++) {
            allNames[idx] = nextName(names, searchFrom);
            searchFrom += allNames[idx].length() + 1; // 更新搜索起始位置
        }
        for(int i =0;i<allNames.length;i++){
            System.out.println(allNames[i]);
        }

        // second stage, create suitable sized array of strings
        // then add code (calling nextName) to populate that array
        // then write code to print the array of strings

        // third stage, add code to use the split method and test it

        System.out.println("Easy way of doing is using split() function");


    }
}
