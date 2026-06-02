package com.demo.test;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class TestStringLongestSubstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			Scanner sc = new Scanner(System.in);

	        System.out.println("Enter A String");
	        String s = sc.next();
	        String ns = s.trim().toLowerCase();
	        
	        int maxLength = 0;

	        for (int i = 0; i < ns.length(); i++) {

	            Set<Character> set = new HashSet<>();
	            int currentLength = 0;

	            for (int j = i; j < ns.length(); j++) {

	                char c = ns.charAt(j);

	                if (set.contains(c)) {
	                    break;
	                }

	                set.add(c);
	                currentLength++;
	            }

	            maxLength = Math.max(maxLength, currentLength);
	        }

	        System.out.println("Output: " + maxLength);
	        sc.close();

	}

}
