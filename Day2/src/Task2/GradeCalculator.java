package Task2;
import java.util.*;

/*✅ 2. Student Grade Calculator

Topic: Control Flow
Task: Read marks of 5 subjects, calculate percentage, and assign grade:

A: ≥90
B: ≥75
C: ≥60
D: ≥40
F: <40
Example Input: 80 90 85 70 75
Expected Output:
Percentage = 80.0
Grade = B
*/

public class GradeCalculator {

	
	

	

		// method to calculate percantage
		static float calc(int[] marks) {
			float total = 0;
			for(int i = 0; i < marks.length; i++) {
				total += marks[i];
			}
			
			return total/5;
		}
		
		

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			int[] marks = new int[5];
			System.out.println("Enter Marks For your Subjects");
			for(int i = 0; i < marks.length; i++) {
				
				marks[i] = sc.nextInt();
			}
			
			float percentage = calc(marks);
			
			if(percentage >= 90) {
				System.out.println("grade = A " );
			}else if(percentage >= 75) {
				System.out.println("grade = B " );
			}else if(percentage >= 60) {
				System.out.println("grade = C " );
			}else if(percentage >= 40) {
				System.out.println("grade = D " );
			}else {
				System.out.println("grade = F " );
			}
			
			
			
			sc.close();
		}

	}

