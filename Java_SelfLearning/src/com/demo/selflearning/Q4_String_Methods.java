package com.demo.selflearning;

public class Q4_String_Methods {

    public static void main(String[] args) {

        
        String str = "Hello";
        System.out.println("Original String: " + str);

        str = str.concat(" Java");
        System.out.println("After Concatenation: " + str);

        
        StringBuffer sbf = new StringBuffer("Hello");

        sbf.append(" Java");
        sbf.insert(5, " World");
        sbf.replace(0, 5, "Hi");

        System.out.println("\nStringBuffer Output: " + sbf);

        
        StringBuilder sbd = new StringBuilder("Hello");

        sbd.append(" Java");
        sbd.insert(5, " World");
        sbd.replace(0, 5, "Hi");

        System.out.println("StringBuilder Output: " + sbd);
    }
}
