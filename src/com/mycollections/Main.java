/**
 *  Java program to store, modify, and update numbers in a LinkedList collection.
 */

package com.mycollections;

import java.util.LinkedList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        List<Integer> numbers = new LinkedList<>();

        // Add.
        numbers.add(9);
        numbers.add(8);
        numbers.add(7);
        numbers.add(6);
        numbers.add(5);
        numbers.add(4);
        numbers.add(3);
        numbers.add(2);
        numbers.add(1);

        // Printing all numbers.
        System.out.println("LinkedList: " + numbers); // Output: LinkedList: [9, 8, 7, 6, 5, 4, 3, 2, 1]

        // Printing quantity of unique numbers.
        System.out.println("Size of collection: " + numbers.size()); // Output: Size of collection: 9

        // Update.
        numbers.add(0);
        numbers.add(10);

        // Printing modified collection.
        System.out.println("Updated LinkedList: " + numbers); // Output: Updated LinkedList: [9, 8, 7, 6, 5, 4, 3, 2,
                                                              // 1, 0, 10]

        // Printing quantity of unique numbers.
        System.out.println("Size of collection: " + numbers.size()); // Output: Size of collection: 11

        // Clear.
        numbers.clear();

    }
}