package kirauna;
import java.util.Scanner;
public class OneDArrSum {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter size of array: ");
   int size = sc.nextInt();
   int array[] = new int [size];
   int sum = 0;
   for (int i = 0; i < size; i++) {
	   System.out.println("Enter value for position " + i + ": ");
	   array[i] = sc.nextInt();
	   sum += array[i];
	   
   }
   for (int i = 0; i < size; i++) {
	   System.out.println(i + "th position : " + array[i]);
   }
   sc.close();
   
	}

}
