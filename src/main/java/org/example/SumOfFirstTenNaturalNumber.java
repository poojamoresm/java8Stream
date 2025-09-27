package org.example;

import java.util.stream.IntStream;

public class SumOfFirstTenNaturalNumber {

    public static void main(String args[]){
        int  n =10;
       int sum = IntStream.rangeClosed(1,10).sum();
       System.out.println("sum of First " +n+ "natural number =" +sum);

       //First even number sum
       int evenNumSum= IntStream.rangeClosed(2,20).filter((num)->num % 2 ==0).sum();
       System.out.println("Sum of first "+n + "Even number is ="+ evenNumSum);
    }
}
