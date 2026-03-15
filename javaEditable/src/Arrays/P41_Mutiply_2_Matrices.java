package Arrays;

public class P41_Mutiply_2_Matrices {

	public static void main(String[] args) {
		int a[][] = {{1,2,3},
					 {4,5,6},
					 {7,8,9}};
		
		int b[][] = {{4,1,2},
					 {0,1,3},
					 {2,1,0}};
		
		int c[][] = new int[3][3];
		
		for(int i = 0;i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				for (int k = 0; k < a[i].length; k++) {
					c[i][j] = c[i][j] + a[i][k] * b[k][j];
				}
			}
		}
		for (int i = 0; i < c.length; i++) {
			for (int j = 0; j < c[i].length; j++) {
				System.out.print(c[i][j] + " ");
			}
			System.out.println();
		}
	}
}
