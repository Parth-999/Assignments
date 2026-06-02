package com.demo.selflearning;

import java.util.HashSet;

class Q17_Employee {

    private int empId;
    private String empName;

    public Q17_Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

   
    @Override
    public int hashCode() {
        return empId;
    }

 
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Q17_Employee e = (Q17_Employee) obj;

        return this.empId == e.empId;
    }

    @Override
    public String toString() {
        return "Q17_Employee [ID=" + empId +
               ", Name=" + empName + "]";
    }
}

public class Q17_Employee_HashSet {

    public static void main(String[] args) {

        HashSet<Q17_Employee> employees = new HashSet<>();

        employees.add(new Q17_Employee(101, "Pranav"));
        employees.add(new Q17_Employee(102, "Rahul"));
        employees.add(new Q17_Employee(101, "Pranav")); 
        employees.add(new Q17_Employee(103, "Amit"));

        System.out.println("Employees in HashSet:");

        for (Q17_Employee e : employees) {
            System.out.println(e);
        }
    }
}
