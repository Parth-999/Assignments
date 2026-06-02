package com.demo.selflearning;


class Emp {
 private int empId;
 private String empName;

 public Emp(int empId, String empName) {
     this.empId = empId;
     this.empName = empName;
 }

 public int getEmpId() {
     return empId;
 }

 public String getEmpName() {
     return empName;
 }
}


abstract class Department {
 abstract void work();
}


class ITDepartment extends Department {

 @Override
 void work() {
     System.out.println("IT Department develops software.");
 }
}

class HRDepartment extends Department {

 @Override
 void work() {
     System.out.println("HR Department manages employees.");
 }
}

public class Q6_OOP_Principles {

 public static void main(String[] args) {

     // Encapsulation
     Emp emp = new Emp(101, "Pranav");
     System.out.println("Employee ID: " + emp.getEmpId());
     System.out.println("Employee Name: " + emp.getEmpName());


     Department d1 = new ITDepartment();
     Department d2 = new HRDepartment();

     d1.work(); 
     d2.work(); 
 }
}
