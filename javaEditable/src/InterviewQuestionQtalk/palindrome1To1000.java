package InterviewQuestionQtalk;

// print palindrome number from 1 to 1000
public class palindrome1To1000 {

	public static void main(String[] args) {
		
		for(int n = 1;n<1000;n++) {
			int temp = n;
			int rev = 0;
			while(temp != 0) {
				int digit = temp % 10;
				rev = rev * 10 + digit;
				
				temp = temp/10;
			}
			if(n == rev) {
				System.out.println(rev);
			}
		}
	}
}