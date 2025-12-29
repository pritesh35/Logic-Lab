package Task3;
import java.util.Scanner;

//3.Find if given Integer is a prime Number or not
//Task: Given an integer element print if given integer is an prime number or not
//Example Input: 17
//Expected Output: 17 is an Prime number

	
	 
public class PrimeORNot {
	
	static boolean isPrime(int num) {
		if(num <= 1) {
			return false;
		}
		if(num == 2) {
			return true;
		}
		
		if(num % 2 == 0) {
				return false;
		}
		
		for(int i = 3; i * i <= num; i+=2) {
			if(num % i == 0) {
				return false;
			}
		}
		return true;
	}

	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the integer");
		int num = sc.nextInt();
		
//		to find isprime
		
		
		if(isPrime(num)) {
			System.out.println("the number is prime");
		}else {
			System.out.println("the number is not a prime number");
		}
		
		
		sc.close();
	}

}


