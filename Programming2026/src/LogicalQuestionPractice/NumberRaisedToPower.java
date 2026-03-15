package LogicalQuestionPractice;

public class NumberRaisedToPower {

	public static void main(String[] args) {
		int n= 2;
		int pow=1;
		
		for (int i = 1; i <=3; i++) {
			pow= pow * n;
		}
		System.out.println(pow);
		System.out.println(Math.pow(2, 3));

	}

}
