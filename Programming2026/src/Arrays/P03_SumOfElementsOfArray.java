package Arrays;

public class P03_SumOfElementsOfArray {

	public static void main(String[] args) {
	
		int [] num = {3,6,5,9,7};
		
		int rem =0;
		
		for (int i = 0; i < num.length; i++) {
			rem = rem + num[i];
		}
		System.out.println(rem);
	}

}
