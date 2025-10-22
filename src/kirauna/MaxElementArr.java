package kirauna;

import java.util.Scanner;

public class MaxElementArr {

	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 
	 int arr[] = new int[5];
	 int max=Integer.MIN_VALUE;
	 System.out.println("Enter the array element: ");
	 
	 for(int i = 0; i <= arr.length-1; i++) {
		 arr[i] = sc.nextInt();
		 
	 }
	 for(int x: arr ) {
		 if(x > max) {
			 max = x;
		 }
	 }
	 System.out.println("Maximum no: " + max);

	}

}
