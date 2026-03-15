package questionPractice;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int n = 370;
		int temp = n;
		int p = countDigit(n);
		int sum = 0;
		
		while(n !=0) {
			int digit = n %10;
			sum = sum + power(digit,p);
			n = n/10;
		}
		if(temp == sum) {
			System.out.println("its a armstrong number");
		}else {
			System.out.println("its not a armstrong number");
		}
	
	}
	public static int power(int n,int p) {
		int pow = 1;
		for(int i = 1;i<=p;i++) {//
			pow = pow * n;
		}
		return pow;
	}
	public static int countDigit(int n) {
		int count = 0;
		while(n!=0) {//it will count the number of digit we have in input
			count++;
			n = n/10;
		}
		return count;
	}

}
