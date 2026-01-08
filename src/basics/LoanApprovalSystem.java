package basics;

import java.util.Scanner;

public class LoanApprovalSystem {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int age = scan.nextInt();
		double salary = scan.nextDouble();
		int creditScore = scan.nextInt();
		
		if(age>=21) {
			if(salary>=25000 && creditScore>=700) {
				System.out.println("LOAN APPROVED");
			}
			else {
				System.out.println("LOAN REJECTED");
			}
		}
		else{
			System.out.println("LOAN REJECTED");
		}
		
		scan.close();

	}

}
