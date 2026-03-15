package InterviewQuestionQtalk;

public class printProdOfPrimeDigitInNum {
	
	public static void main(String[] args) {
		int n = 576;
		int prod = 1;
		while(n != 0) {
			int digit = n % 10;
			if(isPrime(digit)) {
				prod = prod * digit;
			}
			n = n/10;
		}
		System.out.println(prod);
	}
	public static boolean isPrime(int n) {
		int count = 0;
		for(int i = 1;i<= n; i++){
			if(n % i == 0) {
				count++;
			}
		}
		//return count == 2 ? true : false;
		if(count == 2) {
			return true;
		}else {
			return false;
		}
	}
}