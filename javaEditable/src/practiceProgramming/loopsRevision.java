package practiceProgramming;

import java.util.ArrayList;
import java.util.Scanner;

public class loopsRevision {

	public static void main(String[] args) {
		for(int n =1;n<=10;n++) {
			if(n%2==0) {
				System.out.println(n);
			}
		}
		System.out.println("---------------------");
		
	for(int n = 1;n<=20;n++) {
		if(n%3==0 && n%5==0) {
			break;
			}
		if(n % 6==0) {
			continue;
		}
		System.out.println(n);
		}
	
//		Scanner sc = new Scanner(System.in);
//		ArrayList<Integer> a = new ArrayList<Integer>();
//		
//		while(true) {
//			System.out.println("enter input");
//			int n = sc.nextInt();
//			
//			if(n==-1) {
//				a.add(n);
//				break;
//			}else {
//				a.add(n);
//			}
//		} System.out.println(a);
	}
}
