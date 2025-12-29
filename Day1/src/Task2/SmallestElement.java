package Task2;
import java.util.Scanner;


/*
2.Find the smallest element in an array
Task: Given an integer array, find and print the minimum value using a for loop.
Example Input: {10, -3, 25, 7, 0}
Expected Output: -3
*/

public class SmallestElement {
	
public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("Enter the elements of the array");
		for(int i = 0 ; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		
		// compaaring the elements
		int min = Integer.MAX_VALUE;
		for(int i = 0; i < size; i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		
		System.out.println("minimum value is :" + min);
		
		sc.close();
		

	}

}