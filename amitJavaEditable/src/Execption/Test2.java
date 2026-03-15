package Execption;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test2 {

	public static void main(String[] args) {
  
		Scanner sc = new Scanner(System.in);
		int a;
		while(true) {
			try {
			System.out.println("Enter FNo:");
			a= sc.nextInt();
			break;
			}
			catch(InputMismatchException e) {
				System.out.println("ERROR: Enter only integer\n");
				sc.nextLine();
			}
			catch (ArithmeticException e) {
				System.out.println("Do not pass Zero");
			}
		}
		
		while(true) {
			try {
			System.out.println("Enter SrnO:");
			int b = sc.nextInt();
			int c = a/b;
			System.out.println("result= "+ c);
			break;
			}
			catch(InputMismatchException e) {
				System.out.println("ERROR: Enter only integer\n");
				sc.nextLine();
			}
			catch (ArithmeticException e) {
				System.out.println("Do not pass Zero");
			}
		}
		
	}

}
