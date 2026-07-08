package com.sivaji.javainterview.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProblemWithStream {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10,20,10,30,40,20,50);

//    Remove duplicates
        List<Integer> uniqueValues = numbers.stream().distinct().collect(Collectors.toList());
        System.out.println("Remove duplicate values : " +uniqueValues);

//    Sort ascending
        List<Integer> ascendingValue = numbers.stream().sorted().collect(Collectors.toList());
        System.out.println("\nSort Ascending order: " + ascendingValue);

//    Sort descending
        List<Integer> descendingValue = numbers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("\nSort Descending order: " + descendingValue);
//    Sum
        Integer sumValue = numbers.stream().reduce(0, (i1, i2) -> (i1 + i2));
        System.out.println("\nSum value : " + sumValue);
//    Average
        Double avgVal = numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.println("\nAverage Value : " + avgVal);
//    Maximum
        Integer maxNum = numbers.stream().max(Integer::compareTo).orElseThrow();
        System.out.println("\nMaximum Value : " + maxNum);

//    Minimum
        Integer minValue = numbers.stream().min(Integer::compareTo).orElseThrow();
        System.out.println("\nMinimum value : " + minValue);
    }


}
