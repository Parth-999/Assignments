package com.demo.selflearning;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Q19_Stream_Methods {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 4);
        
        System.out.print("Elements: ");
        numbers.stream()
                .forEach(n -> System.out.print(n + " "));
        
        System.out.println();

        
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());

        System.out.println("Squares: " + squares);

        
        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println("Sum: " + sum);

        
        long count = numbers.stream()
                .count();

        System.out.println("Count: " + count);

       
        List<Integer> sortedList = numbers.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Sorted List: " + sortedList);

        
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Even Numbers: " + evenNumbers);

        
       
    }
}
