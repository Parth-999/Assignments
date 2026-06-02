package com.demo.selflearning;

public class Q3_String_Manipulation {

    public static void main(String[] args) {

        String str = "Hello World";

        System.out.println("Original String: " + str);

        
        System.out.println("Length: " + str.length());

       
        System.out.println("Uppercase: " + str.toUpperCase());

        
        System.out.println("Lowercase: " + str.toLowerCase());

        
        System.out.println("Character at index 4: " + str.charAt(4));

        
        System.out.println("Substring (6 to 10): " + str.substring(6, 10));

        
        System.out.println("Contains 'World': " + str.contains("World"));

        
        System.out.println("Index of 'Hello': " + str.indexOf("Hello"));

        
        System.out.println("Replace Hello with Bye: "
                + str.replace("Hello", "Bye"));

        
        System.out.println("Starts with 'Hello': "
                + str.startsWith("Hello"));

        
        System.out.println("Ends with 'World': "
                + str.endsWith("Programming"));

        
        String str2 = "   Beautifull   ";
        System.out.println("Before Trim: '" + str2 + "'");
        System.out.println("After Trim: '" + str2.trim() + "'");

        
        String s1 = "Java";
        String s2 = "Java";
        System.out.println("s1 equals s2: " + s1.equals(s2));

        
        System.out.println("Compare Java with Python: "
                + s1.compareTo("Python"));

        
        System.out.println("Concatenation: "
                + s1.concat(" Programming"));
    }
}
