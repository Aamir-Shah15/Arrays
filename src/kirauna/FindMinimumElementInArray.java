package kirauna;

import java.util.Scanner;
import java.util.Arrays;

public class FindMinimumElementInArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array: ");
		int size = sc.nextInt();
		System.out.println("Enter the of an array: ");
		int arr[] = new int [size];
		
		int min = Integer.MAX_VALUE;
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		for(int x : arr) {
			if(x < min) 
            min = x;
		}
		System.out.println("Array: " + Arrays.toString(arr) + "\n" + "Minimum value: " + min);

	}

}
