package test.demo;

import java.util.Arrays;


import service.demo.BubbleSort;

public class TestBubbleSort {

	public static void main(String[] args) {
		
		int [] arr = {5,3,4,10,6,2,1};
		
		BubbleSort.bubbleSort(arr);
		
		System.out.println(Arrays.toString(arr));

	}

}
