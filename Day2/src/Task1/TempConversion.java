package Task1;
import java.util.*;

//✅ 1. Temperature Converter

	//Topic: Variables & Operators
	//Task: Convert temperature from Celsius to Fahrenheit and vice versa. Ask the user which conversion they want.
	//Example Input:
	//Choice: CtoF
	//Value: 37

	//Expected Output:
	//Fahrenheit = 98.6


public class TempConversion {


	

	
		
		static float C2F(float temp) {
			//convert celcius to fahrenheit
			temp = temp * 9/5 + 32;
			return temp;
		}
		
		static float F2C(float temp) {
			//convert fahrenheit to celcius
			temp = ( temp - 32 ) * 5/9;
			return temp;
		}
		

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("----Welcome to Tempearature converter----");
			System.out.println("------Select the conversion Option------");
			System.out.println("  1. for celcius to fahrenheit  ");
			System.out.println("  2. for fahrenheit to celcius  ");
			System.out.println("");
			System.out.println("Enter Your Choice");
			
			int choice = sc.nextInt();
			
			switch (choice) {
				case 1:
					System.out.print(" Enter Celcius temprature to convert : ");
					float cTemp = sc.nextFloat();
					System.out.println("tempearture in Fahrenhit is : " + C2F(cTemp));
					break;
				case 2:
					System.out.print(" Enter Fahrenheit temprature to convert : ");
					float fTemp = sc.nextFloat();
					System.out.println("tempearture in Celcius is : " + F2C(fTemp));
					break;
				default:
					System.out.println("Enter a Valid input -_-");
			}		
			
			sc.close();
		}

	}

