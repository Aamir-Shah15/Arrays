package kirauna;

import java.util.Scanner;

public class TransposeOfMatrix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the element of row: ");
		int row = sc.nextInt();
		System.out.println("Enter the element of col: ");
		int col = sc.nextInt();
		
		int arr [][] = new int[row][col];
		System.out.println("Enter the element of array: ");
		
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
				System.out.println(" row " + i + " col " + j);
				arr[i][j] = sc.nextInt();
			}
		}
		System.out.println("Original matrix: ");
		for(int x [] : arr) {
			for(int value: x) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
		int Tarr[][] = new int[col][row];
		
		for(int i = 0; i < Tarr.length; i++) {
			for(int j = 0; j < Tarr[i].length; j++) {
				Tarr[j][i] = arr[i][j];
		}
		}
		System.out.println("Transpose matrix: ");
		for(int x [] : Tarr) {
			for(int value: x) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
	}

}
