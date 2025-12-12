package section2;

import javax.swing.*;

public class MultipleAnagram {
    private String[] words;
    private Anagram anagramUtil;

    MultipleAnagram(String input) {
        // 初始化 Anagram 实例
        anagramUtil = new Anagram(input);
        words = input.split("\\s+");
    }

    public void findAnagrams() {
        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if (anagramUtil.isAnagram(words[i], words[j])) {
                    System.out.println( "'" + words[i] + "' and '" + words[j] + "' are anagrams");
                }
            }
        }
    }

    public static void main(String[] args) {
        String userIn = JOptionPane.showInputDialog(null, "Enter words separated by spaces:");
        MultipleAnagram ma = new MultipleAnagram(userIn);
        ma.findAnagrams();
    }
}
