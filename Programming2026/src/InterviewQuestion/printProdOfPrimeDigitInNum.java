package InterviewQuestion;

public class printProdOfPrimeDigitInNum {

	public static void main(String[] args) {
		
		int n= 52;
		
		int prod=1;
		int count=0;
		for (int i = 1; i <=n; i++) {
			if(n % i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("prime");
			while(n !=0) {
				int digit= n % 10;
				prod=prod * digit;
				n=n/10;
			}
			
			System.out.println(prod);
			
		}else {
			System.out.println("Not a prime");
		}

	}

}
