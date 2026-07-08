package com.sivaji.javainterview.java8;

import java.util.List;

public class SecondHighestSalary {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(101, "John", 65000.0),
                new Employee(102, "David", 85000.0),
                new Employee(103, "Alice", 72000.0),
                new Employee(104, "Bob", 90000.0),
                new Employee(105, "Steve", 55000.0),
                new Employee(106, "Mary", 72000.0),
                new Employee(107, "James", 95000.0)
        );

        // SecondHighest Salary without sorting
        Double highestSal = Double.MIN_VALUE;
        Double secondHighestSal = Double.MIN_VALUE;

        for(Employee emp : employees){
            Double salary = emp.getEmpSalary();
            if(salary > highestSal){
                secondHighestSal = highestSal;
                highestSal = salary;
            } else if (salary > secondHighestSal && salary != highestSal) {
                secondHighestSal = salary;
            }
        }
        System.out.println("Highest Salary  : " + highestSal);
        System.out.println("Second Highest Salary : " + secondHighestSal);
    }


}
