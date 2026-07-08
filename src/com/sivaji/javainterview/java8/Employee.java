package com.sivaji.javainterview.java8;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee {

    private Integer empId;
    private String empName;
    private Double empSalary;

    public Employee(Integer empId, String empName, Double empSalary) {
        this.empId = empId;
        this.empName = empName;
        this.empSalary = empSalary;
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public Double getEmpSalary() {
        return empSalary;
    }

    public void setEmpSalary(Double empSalary) {
        this.empSalary = empSalary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", empSalary=" + empSalary +
                '}';
    }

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

        // Return employees earning > 70000
             List<Employee> result =  employees.stream().filter(e -> e.empSalary > 70000.0).collect(Collectors.toList());
             System.out.println("Return employees earning > 70000 : " );
             result.forEach(System.out::println);
        // Sort employees by salary
            List<Employee> sortedBySalary = employees.stream().sorted(Comparator.comparing(Employee::getEmpSalary)).collect(Collectors.toList());
            System.out.println("\nSort employees by salary : " + sortedBySalary);
        // Group employees by salary
            Map<Double, List<Employee>> grpEmployees =  employees.stream().collect(Collectors.groupingBy(Employee::getEmpSalary));
            grpEmployees.forEach((salary, emplist ) -> {
                System.out.print("\nSalary : " + salary + "\n");
                emplist.forEach(System.out::println);
            });
        // Count employees
            Long countEmps = employees.stream().count();
            System.out.println("\n Count employees : " + countEmps);

        // Find highest salary
           Employee highestSal = employees.stream().max(Comparator.comparing(Employee::getEmpSalary)).get();
           System.out.println("\nHighest salary : " + highestSal);


    }
}