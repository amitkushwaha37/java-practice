package LogicalQuestionPractice;

public class ArmStrongNumber {

	public static void main(String[] args) {
		
		int n = 153;
		int temp=n;
		int sum = 0;
		int p= countDigit(n);
		while(n != 0) {
			int digit = n % 10;
			//int power=1;
//			for (int i = 1; i <=p; i++) {
//				power= power * digit;
//			}
			sum=sum + power(digit,p);
			
			n=n/10;
		}
		if (sum==temp) {
			System.out.println("armstrong");
		} else {
			System.out.println("not a armStrong");
		}

	}

	public static int power(int a, int b) {
		int pow=1;
		for (int i = 1; i <=b; i++) {
			pow=pow* a;
		}
		return pow;
	}

	public static int countDigit(int n) {
		int count=0;
		while(n != 0) {
			count++;
			n=n/10;
		}
		return count;
		
	}

}
