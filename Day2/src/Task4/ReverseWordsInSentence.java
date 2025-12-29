package Task4;
import java.util.*;

/*
 * ✅ 4. Reverse Words in a Sentence

Topic: Strings
Task: Given a sentence, reverse each word but keep the word order same.
Example Input: "Java is fun"
Expected Output: "avaJ si nuf"
*/

public class ReverseWordsInSentence {

	public static void main(String[] args) {
		// input
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Sentence");
		String sentence = sc.nextLine();
		
		//reversing 
		
		StringBuilder result = new StringBuilder();
		
		for(String word : sentence.split(" ")) {
			String reverseWord = new StringBuilder(word).reverse().toString();
			result.append(reverseWord + " ");
		}
		
		String output = result.toString().trim();
		
		
		//output
		System.out.println(output);
		
		sc.close();
	}

}
