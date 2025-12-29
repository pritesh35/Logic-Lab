package Task5;

import java.util.*;

//5.Reverse a String but skip non-letter characters
//Task: Reverse only the letters in the string. Non-letters stay in place.
//Example Input: "a,b$c"
//Expected Output: "c,b$a"

public class ReverseAndSKipNonLetters {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a String ");
		String s = sc.next();
		
//		reversing it
		
		// fill sb with s;
		StringBuilder sb = new StringBuilder(s);
		
		
		int i = 0;
		int j = sb.length() - 1;
		while(i <= j) {
			if(sb.charAt(i) >= 'a' && sb.charAt(i) <= 'z') {
				if(sb.charAt(j) >= 'a' && sb.charAt(j) <= 'z') {
					char temp = sb.charAt(i);
					sb.setCharAt(i,sb.charAt(j));  
					sb.setCharAt(j, temp);
					
				}
				j--;
			}
			i++;
		}
		
		System.out.println("Output is " + sb.toString());
		
		
		sc.close();
	}

}

