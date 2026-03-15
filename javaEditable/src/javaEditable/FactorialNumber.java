package javaEditable;

public class FactorialNumber {
	
	public int factorial(int n) {
		if(n == 0 || n == 1) {
			return 1;// factorial of 0 is always 1
		}else {
			return n * factorial(n - 1);
		}
	}
	public static void main(String[] args) {
		FactorialNumber ref = new FactorialNumber();
		int result = ref.factorial(5);
		System.out.println("Factorial of 5 = "+result);
	}

}
