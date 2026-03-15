package Arrays;

public class P14_DenoteElementUntilEqualsToArray {

	public static void main(String[] args) {

		int[] n = { 2, 4, 5, 7, 8 };

		int k = 2;

		int sum = 0;
		for (int i = 0; i < n.length; i++) {
			sum = sum + (n[i] % k);
		}
		System.out.println(sum);
	}

}
