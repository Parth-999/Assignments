package com.demo.test;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.Vector;

public class TestString4 {
	
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		
		Vector<String> v1 = new Vector<>();
		Vector<String> v2 = new Vector<>();
		Vector<String> v3 = new Vector<>();
		
		System.out.println("How Many String");
		int vc = sc.nextInt();
		sc.nextLine();
		
		for(int i=0 ;i <vc; i++)
		{
			System.out.println("Enter a String");
			String s = sc.nextLine();
			v1.add(s);
		}
		
		for(String s : v1)
		{
			if(s.equals(s.toUpperCase()) && s.matches(".*[A-Z].*"))
			{
				v2.add(s);
			}
		}
		
		for(String s : v1)
		{
			char last = Character.toLowerCase(s.charAt(s.length()-1));
			if(last=='a'|| last=='e' || last=='i' || last=='o' || last=='u')
			{
				v3.add(s);
			}
		}
		
		System.out.println("List2 :" + v2 );
		System.out.println("List2 :" + v3 );
		
		BufferedWriter bw;
		try {
			bw = new BufferedWriter(new FileWriter("upper.txt"));
			
			for(String s : v2)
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
			bw = new BufferedWriter(new FileWriter("vowel.txt"));
			
			for(String s : v3)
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
