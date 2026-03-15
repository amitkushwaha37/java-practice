package InterviewQuestion;

public class AddAllDigitsUntliItsSingleDigit {

	public static void main(String[] args) {
		
		int n= 53433;
		int sum=0;
		
		while(n !=0) {
			int digit = n % 10;
			sum += digit;
			n=n/10;
		}
		System.out.println(sum);
		int add=0;
		while(sum !=0) {
			int digit = sum % 10;
			add +=digit;
			sum=sum/10;
		}
		System.out.println(add);

	}

}
