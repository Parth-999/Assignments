package com.demo.selflearning;

public class Q1_Boxing_Unboxing {

    public static void main(String[] args) {

        int num = 50;
        Integer boxedNum = Integer.valueOf(num);

        System.out.println("Primitive value: " + num);
        System.out.println("Boxed value: " + boxedNum);

        Integer autoBoxed = num;
        System.out.println("Auto Boxed value: " + autoBoxed);

        int unboxedNum = boxedNum.intValue();

        System.out.println("Unboxed value: " + unboxedNum);

        int autoUnboxed = autoBoxed;
        System.out.println("Auto Unboxed value: " + autoUnboxed);
    }
}
