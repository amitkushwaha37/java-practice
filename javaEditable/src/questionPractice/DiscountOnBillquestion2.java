package questionPractice;

public class DiscountOnBillquestion2 {

	public static void main(String[] args) {
		int n = 2514795;
		int sumOdd = 0;
		
		while(n != 0) {
			int digit = n % 10 ;
			if(digit % 2 != 0) {
				sumOdd = sumOdd + digit;
			}
			n = n/ 10;
		}
		System.out.println(sumOdd);
	}

}
