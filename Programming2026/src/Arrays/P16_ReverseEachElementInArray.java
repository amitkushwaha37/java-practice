package Arrays;

public class P16_ReverseEachElementInArray {

	public static void main(String[] args) {

		int[] a = { 74, 641, 23, 752, 841 };

		for (int i = 0; i < a.length; i++) {

			int n = a[i];
			int rev = 0;
			while (n != 0) {
				int dig = n % 10;
				rev = rev * 10 + dig; //   4 * 10 +7= 40+7=47

				n = n / 10;
			}

			System.out.print(rev + " ");

		}

	}

}
