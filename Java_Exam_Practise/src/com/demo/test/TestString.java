package com.demo.test;

import java.util.*;
import java.io.*;

public class TestString {

	public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> list1 = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<String> list3 = new ArrayList<>();

        System.out.print("How many strings? ");
        int n = sc.nextInt();

        System.out.println("Enter strings:");
        for (int i = 0; i < n; i++) {
            list1.add(sc.next());
        }

        // Processing
        for (String s : list1) {

            // length > 5 → list2
            if (s.length() > 5) {
                list2.add(s);
            }

            // starts with vowel → list3
            char ch = Character.toLowerCase(s.charAt(0));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                list3.add(s);
            }
        }

        // Display lists
        System.out.println("\nList2 (length > 5): " + list2);
        System.out.println("List3 (starts with vowel): " + list3);

        // Write list2 → data1.txt
        BufferedWriter bw1 = new BufferedWriter(new FileWriter("data1.txt"));
        for (String s : list2) {
            bw1.write(s);
            bw1.newLine();
        }
        bw1.close();

        // Write list3 → data2.txt
        BufferedWriter bw2 = new BufferedWriter(new FileWriter("data2.txt"));
        for (String s : list3) {
            bw2.write(s);
            bw2.newLine();
        }
        bw2.close();

        System.out.println("\nData written to files successfully!");

        sc.close();
    }
}


