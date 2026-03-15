package practiceProgramming;

class p1{
	public int multiply(int a,int b) {
		int result = 0;
		
		for(int i = 0; i<b;i++) {
			result += a;
		}
		 return result;
	}
}
public class multiplyTwoNumberWithoutOperator {

	public static void main(String[] args) {
		p1 p = new p1();
		p.multiply(3,5);
	}

}
