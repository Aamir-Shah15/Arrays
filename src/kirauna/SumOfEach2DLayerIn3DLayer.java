package kirauna;

import java.util.Scanner;

public class SumOfEach2DLayerIn3DLayer {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the layer: ");
	int layer = sc.nextInt();
	System.out.println("Enter the rows: ");
	int rows = sc.nextInt();
	System.out.println("Enter the col: ");
	int cols = sc.nextInt();
	int arr[][][] = new int [layer][rows][cols];
	
	for(int i = 0; i < arr.length; i++) {
		for (int j = 0; j < arr[i].length; j++) {
			for(int k = 0; k < arr[i][j].length; k++) {
				System.out.println("Layer: " + i + " rows " + j + " cols " + cols);
				arr[i][j][k] = sc.nextInt();
				
			}
		}
	}
	System.out.println("3D Array: ");
	for(int  x[][]: arr) {
		for(int y []: x) {
			for(int value: y) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
	}
	
}

}
