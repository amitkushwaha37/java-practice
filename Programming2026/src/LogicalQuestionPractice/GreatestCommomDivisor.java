package LogicalQuestionPractice;

public class GreatestCommomDivisor {

	public static void main(String[] args) {
		
		int a= 12, b = 36;
		int hfm=1;
		
		for (int i = 1; i <=a && i<=b; i++) {
			if(a % i==0 && b % i==0) {
				hfm=i;
			}
			
		}
		
		System.out.println(hfm);
		
		

	}

}
