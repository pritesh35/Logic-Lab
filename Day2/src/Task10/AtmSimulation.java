package Task10;
import java.util.*;
/*
 * ✅ 10. Simple ATM Simulation

Topic: Control Flow & Loops
Task: Simulate an ATM with options:

Check Balance
Deposit
Withdraw
Exit
Start with balance = 1000.
Example Interaction:
Choice: 2
Enter amount: 500
New Balance: 1500
 */

public class AtmSimulation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double balance = 1000.00;
		int choice;
		
		do {
		System.out.println("Enter your choice");
		System.out.println("-----------------");
		System.out.println("1. Check Balance");
		System.out.println("2. Deposit");
		System.out.println("3. Withdraw");
		System.out.println("4. Exit");
		choice = sc.nextInt();
		
		
		switch(choice) {
		case 1:
			System.out.println("Current balance is : " + balance);
			System.out.println();
			break;
			
		case 2:
			System.out.println("Enter the amount to deposit ");
			double deposit = sc.nextDouble();
			balance += deposit;
			System.out.println("New Balance: " + balance);
			System.out.println();
			break;
		
		case 3:
			System.out.println("Enter the amount to Withdraw ");
			double withdraw = sc.nextDouble();
			if(withdraw < balance) {
				balance -= withdraw;
				System.out.println("New Balance: " + balance);
			}else {
				System.out.println("entered amout exceeds your account balance");
			}
			
			System.out.println();
			break;
			
		case 4:
			System.out.println("Thanks for banking");
			System.out.println();
			break;
		
		default:
			System.out.println("Enter valid input");
			
		}
	}while(choice != 4);
	
		sc.close();

	}

}
