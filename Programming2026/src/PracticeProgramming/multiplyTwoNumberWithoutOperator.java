package PracticeProgramming;

public class multiplyTwoNumberWithoutOperator {
	
	public static void multi(int a, int b) {
		
		int temp =0;
		for (int i = 1; i <=b; i++) {
			temp = temp+ a;
		}
		System.out.println(temp);
	}
	
	

	public static void main(String[] args) {
				multi(3,5);
	}

}
