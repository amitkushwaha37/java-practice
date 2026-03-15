package questionPractice;

import java.util.Scanner;

public class FindLeapYear {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int year = sc.nextInt();
		
		
		if(year % 4 == 0 && (year % 100 != 0 || year % 400 ==0)) {
			System.out.println("its a leap year");
		}else {
			System.out.println("its not a leap year");
		}
		
		//we can write in this way also 
		
/*		if(year % 4 == 0) {
			if(year % 100 == 0) {
				if(year % 400 == 0) {
					System.out.println("its a leap year");
				}else {
					System.out.println("its a century year");
				}
			}else {
				System.out.println("its a leap year");
			}
		}else {
				System.out.println("its not a leap year");
		}*/
	}
}
