package Arrays;

import java.util.Scanner;

public class P04_SumOFPrimeElements {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the length");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		
		for(int i = 0;i<a.length;i++) {
			a[i] = sc.nextInt();		
		}
		
		int sum =0;
		
		for(int i = 0;i<a.length;i++) {
			if(isPrimeNumber(a[i])) {
				sum = sum + a[i];
			}
		}
		System.out.println("sum of prime number "+sum);
		
		sc.close();;
	}
	public static boolean isPrimeNumber(int n) {
		if(n < 2) {
            return false;  // Numbers less than 2 are not prime
        }
		
		for(int i = 2;i*i<=n;i++) {
			if(n % i == 0) {
				return false;
			}
		}
		return true;
	}
}
