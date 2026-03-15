package questionPractice;
//count all the digit in given number
public class CountAllDigitsInNumber {

	public static void main(String[] args) {
		int n = 38456;
		int count = 0;
		
		while(n != 0) {
			count++; //we don't need to find digit in the loop
			n = n/10;
		}
		System.out.println("count of digit ="+count);
	}

}
