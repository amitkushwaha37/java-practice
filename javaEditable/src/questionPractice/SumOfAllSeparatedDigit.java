package questionPractice;

//Sum of all the separated digit from number
public class SumOfAllSeparatedDigit {

	public static void main(String[] args) {
		int n = 329;
		int sum = 0;
		
		while(n != 0) {
			int d = n % 10 ;
			sum = sum + d;
			n = n/10;	
		}		
		System.out.println(sum);

	}

}
