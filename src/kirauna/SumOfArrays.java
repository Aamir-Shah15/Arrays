package kirauna;

import java.util.Arrays;
import java.util.Scanner;

public class SumOfArrays {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size: ");
		int size = sc.nextInt();
		int[] arr = new int[size];
		
		System.out.println("Enter the element of the array: ");
		for(int i =0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
        System.out.println("Arrays: " + Arrays.toString(arr));
        int sum = 0;
        for(int i = 0; i < arr.length; i++) {
        	sum += arr[i];
        	
        }
        System.out.println("Sum is: " + sum);
	}

}
