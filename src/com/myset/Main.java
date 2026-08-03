/**
 *  Java program to sort words.
 */

package com.myset;

import java.util.TreeSet;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating words.
        String word = "Application";
        String word1 = "Work";
        String word2 = "Study";
        String word3 = "Result";
        String word4 = "Apartment";

        // Creating TreeSet instance.
        TreeSet<String> mySet = new TreeSet<>();

        // Adding words to mySet.
        mySet.add(word);
        mySet.add(word1);
        mySet.add(word2);
        mySet.add(word3);
        mySet.add(word4);

        // Printing sorted words to console.
        System.out.println(mySet); // Output: [Apartment, Application, Result, Study, Work]

    }
}
