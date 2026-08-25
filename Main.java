package com.neueda.leap;

public class Main {
    public static void main(String[] args) {
        System.out.println("Code Review!");
        
        // Example 1: Redundant nested loop
        int[] numbers = {1, 2, 3, 4, 5};
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers.length; j++) {
                System.out.println("Processing: " + numbers[i]);
            }
        }
        
        // Example 2: Redundant loop that iterates unnecessarily
        for (int i = 0; i < 100; i++) {
            if (i % 2 == 0) {
                System.out.println("Even number: " + i);
            }
        }
        
        // Example 3: Multiple loops processing same data
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Sum so far: " + sum);
        }
        
        // Example 4: Redundant loop with duplicate logic
        for (int i = 0; i < 10; i++) {
            System.out.println("Loop 1: " + i);
        }
        
        for (int i = 0; i < 10; i++) {
            System.out.println("Loop 2: " + i);
        }
    }
}
