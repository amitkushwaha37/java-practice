package Arrays;
//question on qtalk 
import java.util.Scanner;

public class P14_DenoteElementUntilEqualsToArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array length");
		int n = sc.nextInt();
		int k = sc.nextInt();
		
		int a[] = new int [n];
		for(int i = 0; i < a.length;i++) {
			System.out.println("enter the num: ");
			a[i] = sc.nextInt();
		}
		System.out.println(n);
		System.out.println(k);
		
		for(int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
		int sum = 0;
		for(int i = 0;i < a.length;i++) {
			sum = sum +(a[i] % k);
			
//			 while(a[i] % k != 0) {
//				 a[i]--;
//				 sum++;
//		
//			 }
		
		}
		System.out.println(sum);
		
	}
}
