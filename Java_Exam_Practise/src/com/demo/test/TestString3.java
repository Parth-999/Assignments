package com.demo.test;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.Scanner;

public class TestString3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		ArrayList<String> list1 = new ArrayList<>();
		ArrayList<String> list2 = new ArrayList<>();
		ArrayList<String> list3 = new ArrayList<>();
		
		
		System.out.println("How Many String :");
		int c = sc.nextInt();
		sc.nextLine();
		
		for(int i = 0 ;i<c;i++)
		{
			System.out.println("Enter a String :");
			String s = sc.nextLine();
			list1.add(s);
		}
		
		if(list1!=null)
		{
			System.out.println("String Added Succesfully");
		}
		
		for(String s : list1)
		{
			char ch = Character.toLowerCase(s.charAt(0));
			
			if(Character.isLetter(ch) && !(ch=='a'|| ch=='e' || ch=='i' || ch=='o' || ch=='u'))
			{
				list2.add(s);
			}
		}
		
		for(String s : list1)
		{
			String rev = new StringBuilder(s).reverse().toString();
			if(s.equalsIgnoreCase(rev))
			{
				list3.add(s);
			}
		}
		
		System.out.println("\n List2 :" + list2);
		System.out.println("\n List3 :" + list3);
		
		BufferedWriter bw;
		try {
			bw = new BufferedWriter(new FileWriter("consonant.txt"));
			for(String s : list2)
			{
				bw.write(s);
				bw.newLine();
			}
			bw.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		try {
			bw = new BufferedWriter(new FileWriter("palindrome.txt"));
			for(String s : list3)
			{
				bw.write(s);
				bw.newLine();
			}
			bw.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		sc.close();
		

	}

}
