package Arrays;

public class P06_LargestNumberInArray {

	public static void main(String[] args) {

		int n[] = { 1, 2, 3, 4, 56, 7, 9 };

		int large = Integer.MIN_VALUE;

		for (int i = 0; i < n.length; i++) {

			if (n[i] > large) {

				large = n[i];
			}

		}
		System.out.println(large);
	}

}
