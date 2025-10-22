package kirauna;
import java.util.*;
public class ConvStrToArr {

	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter a Sentence: ");
	String str = scan.nextLine();
	
	// convert array to char array
	
	char[] charArray = str.toCharArray();
	
	// Reverse using array 
	
	System.out.println("Reverse string: ");
	for (int i = charArray.length-1; i >= 0; i--) {
		System.out.print(charArray[i]);
	}
	scan.close();
	
}

}
