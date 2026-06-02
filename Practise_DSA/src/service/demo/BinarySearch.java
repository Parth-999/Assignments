package service.demo;

public class BinarySearch {
	
	public static int binarSearch(int[] arr , int searchnum , int low , int high)
	{
		if(low>high)
		{
			return -1;
		}
		
		int mid =0 ;
		
		mid = (low+high)/2;
		
		System.out.println("Low="+ low + "High=" + high + "Mid =" + mid);
		
		if(arr[mid]==searchnum)
		{
			return mid;
		}
		else if(searchnum<arr[mid])
		{
			return binarSearch(arr,searchnum,low,mid-1);		
		}
		else
		{
			return binarSearch(arr,searchnum,mid+1,high);
		}
	}

}
