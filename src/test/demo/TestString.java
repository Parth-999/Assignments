package test.demo;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestString {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		List<String> list1 = new ArrayList<>();
		List<String> list2 = new ArrayList<>();
		List<String> list3 = new ArrayList<>();
		
		System.out.println("No. of Strings");
		int sno = sc.nextInt();
		sc.nextLine();
		
		for(int i=0; i<sno ;i++)
		{
			System.out.println("Enter A String");
			String s = sc.nextLine();
			
			list1.add(s);
		}
		
		for(String l : list1)
		{
			
			if(l.toLowerCase().contains(""))
			{
				list2.add(l);
			}
			
			String rev = new StringBuilder(l).reverse().toString();
			if(l.equalsIgnoreCase(rev))
			{
				list3.add(l);
			}
		}
		
		System.out.println("List2 :" + list2);
		System.out.println("List3 :" + list3);
		
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("upper.txt"));
			
			for(String s : list2)
			{
				bw.write(s);
				bw.newLine();
			}
			
			System.out.println("Small.txt Created and Written");
			bw.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("vowel.txt"));
			
			for(String s : list3)
			{
				bw.write(s);
				bw.newLine();
			}
			
			System.out.println("digits.txt Created and Written");
			bw.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		sc.close();
		
		
				

	}

}
