package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MultiplesOfFive {

    public static void main(String args[]){
        List<Integer> numbers = Arrays.asList(10,25,30,42,50,7,16);

        numbers.stream().filter(num -> num % 5 ==0)
                .collect(Collectors.toList()).forEach(System.out::println);

    }
}
