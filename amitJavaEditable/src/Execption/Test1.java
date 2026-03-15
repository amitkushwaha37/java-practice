package Execption;

import java.util.Scanner;

public class Test1 {

	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       String  s=  sc.nextLine();
       String  d=  sc.nextLine();
		
		try {
		int a = Integer.parseInt( s);
		int b = Integer.parseInt(d);
		int c = a / b;
		System.out.println("result= "+ c);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("please pass two integer in argument");
			
		}
		catch(NumberFormatException e){
			System.out.println("Exception handled");
		}
		finally {
			System.out.println("Done");
		}
		sc.close();
	}

}
