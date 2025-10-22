package kirauna;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int arr[] = new int [5];
		System.out.println("Enter the array element: ");
		
		for(int i = 0; i <= arr.length-1; i++) {
			arr[i] = sc.nextInt();
		}
		int revArr[] = new int [5];
		int j = arr.length-1;
		for(int i = 0; i <= arr.length-1; i++) {
			revArr[j] = arr[i];
			j--;
		}
		System.out.println("Old Array: " + Arrays.toString(arr));
		System.out.println();
       System.out.println("Reversed Array: " + Arrays.toString(revArr));
	}

}
