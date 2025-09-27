package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseWord {

    public static void main(String args[]) {
        String sentence = "Java streams are awesome";
      String reverseString =Arrays.stream(sentence.split(" "))
              .map(word -> new StringBuilder(word).reverse().toString())
                          .collect(Collectors.joining());

      System.out.println("Reverse String is "+reverseString);
    }
}
