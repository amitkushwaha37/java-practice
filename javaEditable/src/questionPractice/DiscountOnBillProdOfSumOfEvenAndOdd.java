package questionPractice;

public class DiscountOnBillProdOfSumOfEvenAndOdd {

	public static void main(String[] args) {
		int n = 2514795;
		int even = 0;
		int odd= 0;
		
		while(n != 0){
			int digit = n % 10;
			if(digit % 2 == 0) {
				even = even + digit;
			}else{
				odd = odd + digit;
			}
			n = n / 10;
		}
		
		System.out.println(even * odd);
	}
}
