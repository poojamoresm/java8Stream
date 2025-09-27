package org.example;

import java.lang.reflect.Array;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostRepeatedElement {

    public static void main(String[] args) {
        //int[] number ={1,2,3,4,2,3,9,7,1,2};

        List<Integer> number = Arrays.asList(10,20,10,30,10);
        /*Arrays.stream(number)
                .boxed()*/
        number.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .max(Comparator.comparingLong(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .ifPresent( num -> System.out.println("most repeated num is= "+num));
    }
}
