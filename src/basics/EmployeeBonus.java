package basics;

import java.util.Scanner;

public class EmployeeBonus {

	public static void main(String[] args) {
			Scanner scan = new Scanner(System.in);
			
			int salary = scan.nextInt();
			int experience = scan.nextInt();
			
			if(salary >= 30000 && experience >= 3 ) {
				System.out.println("BONUS ELIGIBLE");
			}
			else{
				System.out.println("NOT ELIGIBLE");
			}
			
			scan.close();

		
	}

}
