package org.example;

public class SumOfDigits {

    public static void main(String args[]){
        int number = 12345;

        int sum = String.valueOf(number)
                .chars()
                .peek(ch->System.out.println("output of char ->"+ch ))
                .map(Character::getNumericValue)
                .peek(ch->System.out.println("output of char getNumeric value  ->"+ch ))
                .sum();

        System.out.println("Sum of digits is ="+sum);
    }
}
