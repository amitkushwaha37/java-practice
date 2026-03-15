package String;

public class P23_1_Task_ConvertIntToRoman {

	public static void main(String[] args) {
		int num = 1944;

		int[] values = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
		String[] symbols = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };

		String s = "";

		for (int i = 0; i < values.length; i++) {
			while (num >= values[i]) {
				s = s + symbols[i];
				num = num - values[i];
			}
		}
		System.out.println(s);
	}

}
