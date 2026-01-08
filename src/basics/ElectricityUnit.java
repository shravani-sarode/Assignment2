package basics;

import java.util.Scanner;

public class ElectricityUnit {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int unit = scan.nextInt();
		
		if(unit <= 100) {
			System.out.println("LOW USAGE");
		}
		else {
			if(unit<=300) {
				System.out.println("MEDIUM USAGE");
			}
			else {
				System.out.println("HIGH USAGE");
			}
		}
		
		scan.close();

	}

}
