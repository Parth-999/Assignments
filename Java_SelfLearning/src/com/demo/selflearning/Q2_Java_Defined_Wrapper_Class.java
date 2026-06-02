package com.demo.selflearning;

public class Q2_Java_Defined_Wrapper_Class {

    public static void main(String[] args) {

        
        Integer num = Integer.valueOf("999");

        System.out.println("Integer value: " + num);
        System.out.println("Binary: " + Integer.toBinaryString(num));
        System.out.println("Max Value: " + Integer.MAX_VALUE);
        System.out.println("Min Value: " + Integer.MIN_VALUE);

        
        Double d = Double.valueOf("51.67");

        System.out.println("\nDouble value: " + d);
        System.out.println("Rounded value: " + Math.round(d));
        System.out.println("Is NaN: " + d.isNaN());

        
        Character ch = 'Z';

        System.out.println("\nCharacter: " + ch);
        System.out.println("Is Letter: " + Character.isLetter(ch));
        System.out.println("Is Digit: " + Character.isDigit(ch));
        System.out.println("Lowercase: " + Character.toLowerCase(ch));

        
        Boolean flag = Boolean.valueOf("true");

        System.out.println("\nBoolean value: " + flag);
        System.out.println("Parsed Boolean: " + Boolean.parseBoolean("false"));

        
        int primitiveInt = num.intValue();
        double primitiveDouble = d.doubleValue();

        System.out.println("\nPrimitive int: " + primitiveInt);
        System.out.println("Primitive double: " + primitiveDouble);
    }
}
