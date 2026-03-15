package Arrays;

import java.util.Scanner;

public class P02_Array_Introduction {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		String [] names = new String[n];
		
		for (int i = 0; i < names.length; i++) {
			names[i]=sc.nextLine();
		}
		
		for (int i = 0; i < names.length; i++) {
			System.out.println(names[i]);
		}
	sc.close();
	}

}
