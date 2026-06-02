package service.demo;

import java.util.Arrays;

public class Array {
	
	

	private int arr[];
	private int count;
	
	
	public Array() {
		arr = new int[10];
		count=0;
	}
	
	public Array(int size) {
		super();
		arr=new int[size];
		count=0;
	}
	
	public Array(int[]arr , int count)
	{
		this.arr=arr;
		this.count=count;
	}
	
	public int getCapacity()
	{
		return arr.length;
	}
	
	public int getCount()
	{
		return count;
	}
	
	// add at the end
	public boolean add(int z)
	{
		if(count<arr.length)
		{
			arr[count]=z;
			count++;
			return true;
		}
		else
		{
			return false;
		}
	}
	
	// add in between
	public boolean add(int pos , int z) 
	{
		if(count<arr.length && pos<count)
		{
			for(int i=count; i>=pos ; i--)
			{
				arr[i]=arr[i-1];
			}
			
			arr[pos]=z;
			count++;
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public int search(int val)
	{
		for(int i=0;i<count;i++)
		{
			if(arr[i]==val)
			{
				return i;
			}
			
		}
		
		return -1;
	}

	public boolean delete(int pos)
	{
		if(pos<count)
		{
			for(int i = pos+1;i<count;i++)
			{
				arr[i-1]=arr[i];	
			}
			
			arr[count-1]=0;
			count--;
			return true;
			
		}	
		return false;
	}
	
	public boolean deleteByValue(int val)
	{
		int pos = search(val);
		
		boolean res = delete(pos);
		
		if(res)
		{
			System.out.println("Positioned Deleted =" + pos); 
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public void rotate(boolean flag , int num)
	{
		if(flag)
		{
			
			for(int i=1 ; i<=num; i++)
			{
				int temp = arr[count-1];
				
				for(int j=count-1 ;j>0;j--)
				{
					arr[j]=arr[j-1];
				}
				
				arr[0] = temp;
			}
		}
		else
		{
			for(int i=1 ; i<=num; i++)
			{
				int temp = arr[0];
				
				for(int j=0 ;j<count-1;j++)
				{
					arr[j]=arr[j+1];
				}
				
				arr[count-1]=temp;
			}
		}
		
	}
	
	public int[] reverseArray(boolean flag)
	{
		if(flag)
		{
			for(int i=0 , j=count-1 ; i<j ; i++ , j--)
			{
				int temp = arr[i];
				
				arr[i]=arr[j];
				arr[j] = temp;
			}
			return arr;
		}
		else
		{
			int [] arr1 = new int[count];
			
			for(int i=0 , j=count-1 ; i<j ; i++ , j--)
			{
				int temp = arr[i];
				
				arr[i]=arr[j];
				arr[j] = temp;
			}
			
			return arr1;
		}
		
	}
	
	@Override
	public String toString() {
		return "Array [arr=" + Arrays.toString(arr) + ", count=" + count + "]";
	}
			
}	
