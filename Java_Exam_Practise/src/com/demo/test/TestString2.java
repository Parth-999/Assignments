package com.demo.test;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class TestString2 {
	
	
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		
		ArrayList<String> list1 = new ArrayList<>();
		ArrayList<String> list2 = new ArrayList<>();
		ArrayList<String> list3 = new ArrayList<>();
		
		System.out.println("How Many Strings :");
		int sn = sc.nextInt();
		sc.nextLine();
		
		
		for(int i=0 ;i<sn ;i++)
		{
			System.out.println("Enter Strings:");
			String s = sc.nextLine();
			list1.add(s);
		}
		
		for(String s : list1)
		{
			if(s.length()<4)
			{
				list2.add(s);
			}
			
			if(s.matches(".*\\d.*"))
			{
				list3.add(s);
			}
		}
		
		System.out.println("\n List2 :"+ list2);
		System.out.println("\n List3 :"+ list3);
		
		
		try {
			BufferedWriter bwd = new BufferedWriter(new FileWriter("small.txt"));
			for(String s : list2)
			{
				bwd.write(s);
				bwd.newLine();
			}
			bwd.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		try {
			BufferedWriter bwd = new BufferedWriter(new FileWriter("digits.txt"));
			for(String s : list3)
			{
				bwd.write(s);
				bwd.newLine();
			}
			bwd.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		sc.close();
		
		
	}
}

