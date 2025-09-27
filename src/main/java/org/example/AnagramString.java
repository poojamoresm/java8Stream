package org.example;

public class AnagramString {
    public static  void main(String args[]){

        String str ="aBc";
        String str1 ="abc";

        boolean areAnagram = areAnagrams(str,str1);
        System.out.println("Are the String Anagram ? ="+ areAnagram);
    }

    public static boolean areAnagrams(String str, String str1){
        if(str.length() != str1.length())
            return false;
      return  str.chars().sorted().mapToObj(ch ->(char) ch).toList()
                .equals(str1.chars().sorted().mapToObj(ch ->(char) ch).toList());
    }
}
