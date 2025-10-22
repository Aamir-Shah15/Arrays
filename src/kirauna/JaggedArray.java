package kirauna;

import java.util.*;

public class JaggedArray {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
	     System.out.println("Enter the number of classess: " );
		int rows = scan.nextInt();
	    int [][] array	= new int [rows][];
	    
	    for(int i = 0; i < array.length; i++) {
	    	System.out.println("Enter a number of student present in each classess ");
	    	int cols = scan.nextInt();
	        array[i] = new int [cols];
	    }
	    
	    for(int i = 0 ; i < array.length;i++) {
	    	for(int j = 0; j < array[i].length; j++) {
	    	 System.out.println("Enter the data : "+"class: " + i + " student: " + j);
	    		array[i][j] = scan.nextInt();
	    	}
	    }
	    
	    for(int i = 0; i < array.length; i++) {
	    	for(int j = 0; j < array[i].length; j++) {
	    		System.out.print(array[i][j] + " ");
	    	}
	    	System.out.println();
	    }
	}

}
