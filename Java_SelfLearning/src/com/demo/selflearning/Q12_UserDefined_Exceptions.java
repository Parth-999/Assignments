package com.demo.selflearning;

//User Defined Checked Exception
class InvalidAgeException extends Exception {

 public InvalidAgeException(String message) {
     super(message);
 }
}

//User Defined Unchecked Exception
class InvalidSalaryException extends RuntimeException {

 public InvalidSalaryException(String message) {
     super(message);
 }
}

public class Q12_UserDefined_Exceptions {


 static void checkAge(int age) throws InvalidAgeException {
     if (age < 18) {
         throw new InvalidAgeException(
                 "Age must be 18 or above.");
     }
     System.out.println("Valid Age");
 }


 static void checkSalary(double salary) {
     if (salary < 0) {
         throw new InvalidSalaryException(
                 "Salary cannot be negative.");
     }
     System.out.println("Valid Salary");
 }

 public static void main(String[] args) {

     
     try {
         checkAge(16);
     } catch (InvalidAgeException e) {
         System.out.println("Checked Exception: "
                 + e.getMessage());
     }

     
     try {
         checkSalary(-5000);
     } catch (InvalidSalaryException e) {
         System.out.println("Unchecked Exception: "
                 + e.getMessage());
     }
 }
}
