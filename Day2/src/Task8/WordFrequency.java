package Task8; 
import java.util.*;

/*
 * ✅ 8. Count Frequency of Each Word

Topic: Strings & Arrays
Task: Given a sentence, count how many times each word appears.
Example Input: "Java is fun and Java is powerful"
Expected Output:
Java: 2
is: 2
fun: 1
and: 1
powerful: 1
 */

public class WordFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the sentence");
		String s = sc.nextLine();
		
		HashMap<String, Integer> map = new HashMap<>();
		
		for(String word : s.split(" ")) {
			if(!map.containsKey(word)) {
				map.put(word, 1);
			}else {
				map.put(word, map.get(word) + 1);
			}
		}
		
		System.out.println(map.entrySet());
		sc.close();
		
	}

}
