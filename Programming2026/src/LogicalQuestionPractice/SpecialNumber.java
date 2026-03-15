package LogicalQuestionPractice;

public class SpecialNumber {

	public static void main(String[] args) {
		
		int n = 39;
		int temp = n;
		int sum =0;
		int prod = 1;
		
		while(n != 0) {
			int digit = n % 10;
			sum=sum +digit;
			prod =prod * digit;
			n = n/10;
		}
		 if(temp==sum+prod) {
			 System.out.println("special");
		 }else {
			System.out.println("not specisl");
		 }

	}

}
