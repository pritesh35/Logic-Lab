package Task1;

/* 
1.Reverse a String
Task: Print the reverse of a given string.
Example Input: "Mumbai"
Expected Output: "iabmuM"
*/

import java.util.Scanner;

public class ReverseString {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String input = sc.next();
		int len = input.length();
		
		
		char[] temp = new char[len];
		for(int i = 0; i < len; i++){
			temp[i] = input.charAt(len - i - 1);
		}
		
		String output = new String(temp);
		
		System.out.println(output);
		
		sc.close();
	}
}
