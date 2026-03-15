package questionPractice;

//find GCD(Highest Common Factor)

public class GreatestCommonDivisor {

	public static void main(String[] args) {
		int a =12,b = 36;
		int gcd = 1;
		
		for(int i = 1;i <=a && i<=b; i++) {
			if(a % i == 0 && b % i == 0) {
				gcd = i;
			}
		}
		System.out.println(gcd);
	}

}
 