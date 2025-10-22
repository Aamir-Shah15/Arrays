package kirauna;
import java.util.Scanner;
public class OneDarrayuserinput {
public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
    System.out.println("enter the size of the array: ");	
	int size = scan.nextInt();
	int [] array = new int [size];
	for (int i = 0; i < array.length; i++) {
		System.out.println("Enter value for position  " );
		array[i] = scan.nextInt();
	}
	System.out.println("Retrieving data");
	for (int i = 0; i < array.length; i++) {
		System.out.println(i + "th position: " + array[i]);
	}
	scan.close();
}
}
