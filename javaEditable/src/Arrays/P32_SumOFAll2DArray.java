package Arrays;

public class P32_SumOFAll2DArray {

	public static void main(String[] args) {
		int a[][] = {{1,2,3,4,},{5,6,7,8},{11,22,33,44}};
		
		int sum = 0;
		
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				sum = sum + a[i][j];
			}
		}
			System.out.println(sum);
	}
}
