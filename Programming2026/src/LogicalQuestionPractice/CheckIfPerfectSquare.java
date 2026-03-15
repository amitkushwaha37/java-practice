package LogicalQuestionPractice;

public class CheckIfPerfectSquare {

	public static void main(String[] args) {
		
		int n=16;
		
		boolean isperfectsquare= false;
		
		for (int i = 0; i * i <=n; i++) {
			if(i * i==n) {
				isperfectsquare= true;
			}
		}
		if(isperfectsquare) {
			System.out.println("perfect" + n);
		}else {
			System.out.println("not perfect");
		}

	}

}
