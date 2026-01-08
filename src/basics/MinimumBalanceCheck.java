package basics;

import java.util.Scanner;

public class MinimumBalanceCheck {

	public static void main(String[] args) {
			Scanner scan = new Scanner(System.in);
			
			System.out.print("Enter Amount : ");
			double b = scan.nextDouble();
			
			if(b >= 1000) {
				System.out.println("BALANCE OK");
			}
			else {
				System.out.println("LOW BALANCE");	
			}
			
			scan.close();
			
		}

}
