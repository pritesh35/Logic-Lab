package Task7;
import java.util.*;
/*
 * ✅ 7. Sum of Even and Odd Numbers Separately

Topic: Loops & Control Flow
Task: Read n numbers and print sum of even numbers and sum of odd numbers separately.
Example Input: 5 numbers: 2 3 4 5 6
Expected Output:
Sum of Even = 12
Sum of Odd = 8
 */

public class EvenOddSumm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("Enter the elements of the array");
		for(int i = 0 ; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		
		int evenSum = 0;
		int oddSum = 0;
		
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] % 2 == 0) {
				evenSum += arr[i];
			}else {
				oddSum += arr[i];
			}
		}
		
		System.out.println("Sum of even : " + evenSum);
		System.out.println("Sum of odd : " + oddSum);
		sc.close();

	}

}
