package LogicalQuestionPractice;

public class LeastCommonMultiple {

	public static void main(String[] args) {
		
		int a=5, b=20;
		int rem=0;
		
		for (int i = 1; i <=a && i<=b; i++) {
			if(a % i==0 && b % i ==0) {
				rem=i;
			}
			System.out.println(rem);
		}
		int lcm= a*b / rem;
		System.out.println(lcm);
		System.out.println(rem);

	}

}
