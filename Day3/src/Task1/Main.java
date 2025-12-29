package Task1;
import java.util.*;

/*
 * 1) Expression Evaluator (No eval)
Objective: Parse and evaluate a simple arithmetic expression string like "12 + 3 * 4 - 5 / 2".
Requirements

Support + - * / with correct precedence (* / > + -).
Tokenize the input string using loops and string methods only.
Disallow floating-point; perform integer arithmetic (truncate division).
Use a method int evaluate(String expr) that returns the result.
Use Integer.parseInt, Character.isDigit (wrapper class utilities).
Use at least one for loop and one while loop; use continue to skip spaces.
Validate input; if invalid, print a message and exit gracefully.

Input (console)
12 + 3 * 4 - 5 / 2

Output
Result: 21

Constraints

No external libraries; no ScriptEngine.
Comment your tokenizer and parser logic with clear block comments.
Follow naming conventions and small, cohesive methods.
 */

public class Main {
	
	static int evaluate(String exp) {
		
		int len = exp.length();
		// eliminating edge cases
		
		if(!Character.isDigit(exp.charAt(len - 1))) {
			System.out.println("Invalid Character ");
		}
		
		// going with two stack method;
		
		int[] num = new int[len];
		int numCount = 0;
		int[] operator = new int[len];
		int opCount = 0;
		
		
		
		for(int i = 0; i < len; i++) {
			char c = exp.charAt(i);
			
			if (c == ' ') continue;
			
			// if character is digit
			if(Character.isDigit(c)) {
				int val = 0;
			
				while(i < len && Character.isDigit(exp.charAt(i))) {
					val = val * 10 + (exp.charAt(i) - '0');
					i++;
				}
				i--;
				
				if(opCount > 0 && (operator[opCount -1] == '*' || operator[opCount -1] == '/' ) ) {
					int lastNum = num[numCount - 1];
					int lastOp = operator[opCount - 1];
					
					if(lastOp == '*') {
						num[numCount - 1] = lastNum * val;
					}else {
						num[numCount - 1] = lastNum / val;
					}
					opCount--;
				}
				else {
					num[numCount++] = val;
				}
			} 
			// if character is sign
			else if(c == '+' || c == '-' ||c == '/' || c == '*' ) { 
					operator [opCount++] = c;
				}
			else {
                System.out.println("Invalid Character Found: " + c);
                System.exit(0);											// Gracefully exiting
            }
		}
		
		int result = num[0];
		for(int i = 0; i < opCount; i++) {
			if(operator[i] == '+') {
				result += num[i+1];
			}else if(operator[i] == '-'){
				result -= num[i +1];
			}
		}
		return result;
	}
	
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an simple Airthmeetic expression");
		String exp = sc.nextLine();
		exp = exp.trim();
		if(exp.isEmpty()) {
			System.out.println("Empty expressions are not allowed");
			System.exit(0);  											// Gracefully exiting
		}
		
		int result = evaluate(exp);
		System.out.println("Result: " + result);
		
		sc.close();
	}
}
