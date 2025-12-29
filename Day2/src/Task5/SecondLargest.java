package Task5;
import java.util.*;
/*✅ 5. Find Second Largest Number

Topic: Arrays
Task: Given an array, find the second largest element without sorting.
Example Input: {10, 25, 7, 30, 15}
Expected Output: 25
*/

public class SecondLargest {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n = sc.nextInt();
		System.out.println("Enter the elements ");
		int[] arr = new int[n];
		
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
 		}
		
		int max = Integer.MIN_VALUE;
		int sMax = Integer.MIN_VALUE;
		
		for(int i = 0; i < n; i++) {
			if(arr[i] > max) {
				sMax = max;
				max = arr[i];
				
			} else if ( arr[i] > sMax) {
				sMax = arr[i];
			}
		}
		
		System.out.println(sMax);
	}
}
