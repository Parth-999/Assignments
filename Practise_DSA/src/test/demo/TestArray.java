package test.demo;

import java.util.stream.IntStream;

import service.demo.Array;

public class TestArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Array obj = new Array();
		System.out.println(obj.getCapacity());
		
		obj.add(10);
		obj.add(15);
		obj.add(20);
		obj.add(30);
		
		System.out.println(obj);
		
		boolean res = obj.add(50);
		{
			if(res)
			{
				System.out.println("Added Succesfully");
			}
			else
			{
				System.out.println("Not Added");
			}
		}
		
		boolean res1 = obj.add(4, 25);
		{
			if(res1)
			{
				System.out.println("Added Succesfully");
			}
			else
			{
				System.out.println("Not Added");
			}
		}
		
		System.out.println(obj.search(20));
		System.out.println(obj);
		
		boolean del = obj.delete(1);
		
		{
			if(del)
			{
				System.out.println("Deleted Succesfully");
				System.out.println(obj);
			}
			else
			{
				System.out.println("Not deleted");
			}
		}
		
		boolean delval = obj.deleteByValue(50);
		
		{
			if(delval)
			{
				System.out.println("Deleted Succesfully");
				System.out.println(obj);
			}
			else
			{
				System.out.println("Not deleted");
			}
		}
		
		
		System.out.println("Rotated");
		obj.rotate(true, 2);
		System.out.println(obj);
		
		
		int [] arr1=obj.reverseArray(false);
		System.out.println("original array"+obj);
		IntStream.of(arr1).forEach(e->System.out.println(e));
	}

}
