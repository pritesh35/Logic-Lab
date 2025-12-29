package Task4;
import java.util.*;

//4.Count frequency of each letter (a–z)
//Task: Given a string, count how many times each letter a–z appears (Assume all characters are lowercase; skip non-letters). Print letters with non-zero counts.
//Example Input: "bab!!" (Assume all letters in String are lowercase.)
//Expected Output: b:2, a:1


public class LetterFrequency {


	public static void main(String[] args) {
		
		int[] count = new int[26];
		
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a String ");
		String s = sc.nextLine().toLowerCase();  // to count letter which is also in uppercase
		// for counting letters
		for(int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if(ch >= 'a' && ch <= 'z' ) {
				count[ch - 'a'] += 1;
			}
		}
		
		// for printing solution
		
		for(int i = 0; i < 26; i++) {
			if(count[i] > 0) {
				char letter = (char) (i + 'a');
				System.out.println(letter + " : " + count[i]);
			}
		}
		
		sc.close();
	}

}

