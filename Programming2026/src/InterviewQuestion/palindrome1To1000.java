package InterviewQuestion;

public class palindrome1To1000 {

	public static void main(String[] args) {

		int n = 100;

		for (int i = 0; i < n; i++) {

			int t = i;
			int rev = 0;
			while (t != 0) {
				int digit = t % 10;
				rev = rev * 10 + digit;
				t = t / 10;
			}

			if (i == rev) {
				System.out.println(rev);
			}

		}
	}

}
