package kirauna;

import java.util.Scanner;
import java.util.Arrays;
public class SumOfEvenNumberInArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array: ");
		int size = sc.nextInt();
		System.out.println("Enter the element of array: ");
		int arr[] = new int[size];
		
		for(int i = 0; i < arr.length; i++) {
		arr[i] = sc.nextInt();
		}
		int sum = 0;
		for(int x : arr) {
			if(x % 2 == 0) {
				sum += x;
			}
		}
		System.out.println("Array: " + Arrays.toString(arr) + " \n " + "Sum " + sum);

	}

}
