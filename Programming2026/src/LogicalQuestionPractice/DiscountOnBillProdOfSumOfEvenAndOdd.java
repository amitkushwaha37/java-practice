package LogicalQuestionPractice;

public class DiscountOnBillProdOfSumOfEvenAndOdd {

	public static void main(String[] args) {
		
		int n = 56329;
		int sumE=0;
		int sumO=0;
		
		while(n != 0){
			int digit = n % 10;
			if(digit % 2 ==0) {
				sumE = sumE + digit;
			}else {
				sumO= sumO + digit;
			}
			n=n/10;
		}
		System.out.println( sumE * sumO);

	}

}
