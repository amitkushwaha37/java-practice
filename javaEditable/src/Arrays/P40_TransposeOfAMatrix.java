package Arrays;

//transpose of a matrix

public class P40_TransposeOfAMatrix {

	public static void main(String[] args) {
		int a[][] = {{1,2,3},
				     {4,5,6},
					 {7,8,9},
					 {2,3,4}
					};
		
		int cols = a[0].length;
		System.out.println(cols);
		int rows = a.length;
		System.out.println(rows);
		
		
		for (int i = 0; i < cols; i++) {
			for (int j = 0; j < rows; j++) {
				System.out.print(a[j][i] + " ");
			}
			System.out.println();

		}
		
	}

}
