package questionPractice;
//sum of each digit’s factorial is the input number itself.
public class StrongNumber {

	public static void main(String[] args) {
		int n = 145;
		int factSum = 0;
		int temp = n;
		
		while(n != 0) {
			int digit = n % 10;
			factSum = factSum + factorial(digit);
			n = n/10;
		}
		if(temp == factSum) {
			System.out.println("its a strong number");
		}else {
			System.out.println("its not a strong number");
		}
	}
	public static int factorial(int digit) {
		int fact =1;
		for(int i = 1;i<=digit;i++) {
			fact = fact*i;
		}
		return fact;
	}

}
