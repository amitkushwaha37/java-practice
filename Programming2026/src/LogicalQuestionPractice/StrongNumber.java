package LogicalQuestionPractice;

public class StrongNumber {

	public static void main(String[] args) {
		int a =145;
		int original = a;
		int sum=0;
		while(a !=0) {
			int digit = a % 10;
			int fact = 1;
			for (int i = 1; i <=digit; i++) {
				
					fact = fact * i;
				
			}
				sum = sum + fact; 
				a= a/10;
		}
		
		if(sum==original) {
			System.out.println("strong number");
		}
		else {
			System.out.println("not strong");
		}
		

	}

}
