package Arrays;

public class P40_Mutiply_2_Matrices {

	public static void main(String[] args) {
		
		int a[][] = {{1,2,3},
				 {4,5,6},
				 {7,8,9}};
	
	int b[][] = {{4,1,2},
				 {0,1,3},
				 {2,1,0}};
	
	for (int i = 0; i < a.length; i++) {
		for (int j = 0; j < b[i].length; j++) {
			int sum = 0;
			for (int k = 0; k < b[i].length; k++) {
				sum=sum+ (a[i][k] * b[k][j]);
			}
			System.out.print(sum + " ");
		}
		System.out.println();
	}

}

}
