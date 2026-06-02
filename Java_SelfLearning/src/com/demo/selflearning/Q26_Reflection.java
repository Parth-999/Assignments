package com.demo.selflearning;

import java.lang.reflect.Method;

class Employee2 {

    private void displayMessage() {
        System.out.println("Private method invoked successfully of Employee2 Class!");
    }
}

public class Q26_Reflection {

    public static void main(String[] args) {

        try {

            Employee2 emp = new Employee2();

          
            Method method =
                    Employee2.class.getDeclaredMethod("displayMessage");

           
            method.setAccessible(true);

          
            method.invoke(emp);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
