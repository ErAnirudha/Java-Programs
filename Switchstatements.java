package statements;

import java.util.Scanner;

public class Switchstatements {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Day selection for Provide day input from 1 to 7: ");
		String input=sc.nextLine();

		int day=Integer.parseInt(input);
		switch(day){
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("Thursday");
			break;
		case 5:
			System.out.println("Friday");
			break;
		case 6:
			System.out.println("Saturday");
			break;
		case 7:
			System.out.println("Sunday");
			break;
		default:
			System.out.println("select proper day for inputs ");
		}
		sc.close();

	}

}
/*  
 * Java Switch Statements
Instead of writing many if..else statements, you can use the switch statement.

Think of it like ordering food in a restaurant: If you choose number 1, you get Pizza. If you choose 2, you get a Burger. If you choose 3, you get Pasta. Otherwise, you get nothing.

The switch statement selects one of many code blocks to be executed:

When Java reaches a break keyword, it breaks out of the switch block.

This will stop the execution of more code and case testing inside the block.
 *  
 *  */

