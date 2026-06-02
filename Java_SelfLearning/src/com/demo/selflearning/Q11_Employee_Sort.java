package com.demo.selflearning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Q11_Employee_Sort {

    public static void main(String[] args) {

        ArrayList<Q11_Employee> employees = new ArrayList<>();

        employees.add(new Q11_Employee(103, "Amit", 45000));
        employees.add(new Q11_Employee(101, "Rahul", 55000));
        employees.add(new Q11_Employee(102, "Priya", 50000));

        System.out.println("Original List:");
        for (Q11_Employee e : employees) {
            System.out.println(e);
        }

        
        Collections.sort(employees);

        System.out.println("\nSorted by ID (Comparable):");
        for (Q11_Employee e : employees) {
            System.out.println(e);
        }

        
        Collections.sort(employees, new Comparator<Q11_Employee>() {

            @Override
            public int compare(Q11_Employee e1, Q11_Employee e2) {
                return e1.getName().compareTo(e2.getName());
            }
        });

        System.out.println("\nSorted by Name (Comparator):");
        for (Q11_Employee e : employees) {
            System.out.println(e);
        }

       
        Collections.sort(employees, new Comparator<Q11_Employee>() {

            @Override
            public int compare(Q11_Employee e1, Q11_Employee e2) {
                return Double.compare(e1.getSalary(), e2.getSalary());
            }
        });

        System.out.println("\nSorted by Salary (Comparator):");
        for (Q11_Employee e : employees) {
            System.out.println(e);
        }
    }
}
