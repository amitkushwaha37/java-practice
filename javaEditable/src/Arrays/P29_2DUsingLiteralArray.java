package Arrays;

public class P29_2DUsingLiteralArray {

	public static void main(String[] args) {
		int[][] a= {{10, 20, 30},{11, 12, 13, 14},{1, 3, 5, 7, 9}};
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.println(a[i][j]);
			}
		}
	}

}
