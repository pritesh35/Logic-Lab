package Task6;
import java.util.*;
/*
 * ✅ 6. Palindrome Checker

Topic: Strings & Methods
Task: Write a method isPalindrome(String s) that checks if a string is a palindrome. Ignore case.
Example Input: "Madam"
Expected Output: Palindrome

 */

public class PalindromeChecker {
	
	static boolean isit(String s) {
		
		for(int i = 0; i < s.length()/2; i++) {
			int j = s.length() - i - 1;  // 5 - 0 - 1 == 4
			char start = s.charAt(i);
			char end = s.charAt(j);
			if(start != end) {
				return false; // mismatch
			}
		}
		
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		String s = sc.next().toLowerCase();
		
		
		
		if(isit(s)) {
			System.out.println("palindrome");
		}else {
			System.out.println("not palindrome");
		}
		sc.close();

	}

}
