package Recursion;

public class Recursion {

	public static void test(int n) {
		if(n>0) {
			
			System.out.println(n);
			test(n-5);
		}
		System.out.println(n);
	}
	public static void main(String[] args) {
		System.out.println("recursion starts");
		test(16);
		System.out.println("recursion ends");
	}
}
