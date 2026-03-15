package Arrays;

public class P38_AdditionOf2Matrices {

	public static void main(String[] args) {
		int a[][] = {{1,2,3},{4,5,6},{7,8,9}};
		int b[][] = {{4,1,2},{1,2,3},{2,1,0}};
		
		for (int i = 0; i < b.length; i++) {
			for (int j = 0; j < b[i].length; j++) {
				System.out.print(a[i][j] + b[i][j] + " ");
			}
			System.out.println();
		}

	}

}
