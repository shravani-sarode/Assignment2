package basics;

import java.util.Scanner;

public class VoteEligibilityCheck {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter Your Age : ");
		int age = scan.nextInt();
		
		if(age >= 18) {
			System.out.println("ELIGIBLE");
		}
		else {
			System.out.println("NOT ELIGIBLE");	
		}
		
		scan.close();
		
	}

}
