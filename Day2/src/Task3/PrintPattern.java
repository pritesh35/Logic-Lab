package Task3;
/*
 ✅ 3. Print Pattern (Loops)

Topic: Loops
Task: Print the following pattern for n=4:
*
* *
* * *
* * * *
*/

import java.util.*;

public class PrintPattern {

	public static void main(String[] args) {
		
		// input
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n");
		int n = sc.nextInt();
		
		for(int i = 0; i < n; i++) {
			for(int j = 0; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
			
		}
		
		//output
		
		
		sc.close();
	}

}
