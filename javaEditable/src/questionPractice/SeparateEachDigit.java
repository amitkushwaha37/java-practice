package questionPractice;

//separate and print each digit from number
public class SeparateEachDigit {

	public static void main(String[] args) {
		int n = 329;
		
		while(n != 0) {
			int d = n % 10;
			System.out.println(d);
			n = n/10;
		}
	}

}
