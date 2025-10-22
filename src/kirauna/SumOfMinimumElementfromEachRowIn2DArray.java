package kirauna;

import java.util.Scanner;

public class SumOfMinimumElementfromEachRowIn2DArray {

	public static void main(String[] args) {
	
		        Scanner sc = new Scanner(System.in);

		        // Step 1: Ask user for number of rows and columns
		        System.out.print("Enter number of rows: ");
		        int rows = sc.nextInt();

		        System.out.print("Enter number of columns: ");
		        int cols = sc.nextInt();

		        // Step 2: Create 2D array
		        int[][] arr = new int[rows][cols];

		        // Step 3: Take input for array
		        System.out.println("Enter elements of the array:");
		        for (int i = 0; i < rows; i++) {
		            for (int j = 0; j < cols; j++) {
		                arr[i][j] = sc.nextInt();
		            }
		        }

		        int sumOfMins = 0;

		        // Step 4 & 5: Find minimum in each row and sum them
		        for (int i = 0; i < rows; i++) {
		            int min = arr[i][0]; // assume first element is min
		            for (int j = 1; j < cols; j++) {
		                if (arr[i][j] < min) {
		                    min = arr[i][j];
		                }
		            }
		            sumOfMins += min;
		        }

		        // Print result
		        System.out.println("Sum of minimum elements from each row: " + sumOfMins);
		    }
		


	}


