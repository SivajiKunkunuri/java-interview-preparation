package com.sivaji.javainterview.java8;

import java.util.HashMap;
import java.util.Map;

public class MostFrequentCharacter {

    public static void main(String[] args) {

        String str = "programming";

        Map<Character, Integer> map = new HashMap<>();

        // Count character frequency
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        char mostFrequentChar = ' ';
        int maxCount = 0;

        // Find the character with maximum frequency
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequentChar = entry.getKey();
            }
        }

        System.out.println("Most Frequent Character : " + mostFrequentChar);
        System.out.println("Frequency : " + maxCount);
    }
}
