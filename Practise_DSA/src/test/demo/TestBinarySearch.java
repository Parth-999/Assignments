package test.demo;

import service.demo.BinarySearch;

public class TestBinarySearch {

	public static void main(String[] args) {
		
		int [] arr = {1,2,3,4,5,6,7,8,9,10};
		
		int pos = BinarySearch.binarSearch(arr, 1, 0, 9);
		
		System.out.println("Postion of The Number = "+ pos);

	}

}
