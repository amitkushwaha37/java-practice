package LogicalQuestionPractice;

public class SumOfAllFactorOfNumber {

	public static void main(String[] args) {
		
		int factor = 6;
		int sum = 0;
		
		for (int i = 1; i <=factor; i++) {
			if(factor % i ==0) {
				sum = sum + i;
			}
			
		}
			System.out.println(sum);
	}

}
