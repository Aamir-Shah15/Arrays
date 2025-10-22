package kirauna;

import java.util.Arrays;
import java.util.Scanner;

public class FindMaximumElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array: ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter the element of array: ");
		int max = Integer.MIN_VALUE;
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		for(int a : arr) {
			if(a > max) {
				max = a;
			}
			
			
		}
		System.out.println("Array: " + Arrays.toString(arr) + " \n " + " Maximum value: " + max);
		

	}

}
