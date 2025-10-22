package kirauna;

import java.util.Scanner;

public class SumOfMinimumEelementFromEachRow {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the row: ");
		int row = sc.nextInt();
		
		System.out.println("Enter the col: ");
		int col = sc.nextInt();
		
		int arr[][] = new int [row][col];
		
		for(int i = 0; i <= arr.length-1; i++) {
			for(int j = 0; j <= arr.length-1; j++) {
				System.out.println("row" + i + "col" + j );
				arr[i][j] = sc.nextInt();
			}
		 }
		int sum = 0;
		for(int i = 0; i <= arr.length-1; i++) {
			
			int min = arr[i][0];
			for (int j = 0; j <= arr.length-1; j++) {
			if(arr[i][j]  < min) {
					
					min = arr[i][j];
				}
			}
			sum += min;
		}
		System.out.println("Sum is: " + sum);

	}
	

}
