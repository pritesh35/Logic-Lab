package Task9;
import java.util.*;

/*
 * ✅ 9. Factorial Using Recursion

Topic: Methods
Task: Write a recursive method factorial(int n) and print factorial of a given number.
Example Input: 5
Expected Output: 120

 */



public class FactorialUsingRecursion {
	
	static int Fact(int n) {
		if(n <= 1) {
			return 1;
		}
		return n * Fact(n -1);
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		
		System.out.println(Fact(n));
		sc.close();
	}

}
