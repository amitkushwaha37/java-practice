package questionPractice;
// A “special number” is sum of ( sum of its digits and the product of its digits).
public class SpecialNumber {

	public static void main(String[] args) {
		int n = 39;
		int temp = n;
		int sum = 0;
		int prod = 1;
		
		while(n != 0) {
			int digit = n % 10;
			sum = sum + digit;
			prod = prod * digit;
			n=n/10;
		}
		if(temp == sum + prod) {
			System.out.println("its a special number");
		}else {
			System.out.println("its not a special number");
		}
	}

}
