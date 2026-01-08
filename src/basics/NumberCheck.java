package basics;

import java.util.Scanner;

public class NumberCheck {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println(" ");
		int num = scan.nextInt();
		
		if(num>0) {
			System.out.println("POSITIVE");
		}
		else if(num<0) {
			System.out.println("NEGATIVE");
		}
		else if(num==0) {
			System.out.println("ZEROS");
		}
		scan.close();
	}

}
