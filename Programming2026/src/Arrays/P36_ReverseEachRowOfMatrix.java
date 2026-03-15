package Arrays;

public class P36_ReverseEachRowOfMatrix {
	
	public static void main(String[] args) {
		
		int a[][] = {{1,2,3},{4,5,6},{7,8,9}};
		
		for (int i = 0; i < a.length; i++) {
//			for (int j = a[i].length-1; j >=0; j--) {
//				System.out.print(a[i][j] + " ");
//			}
//			System.out.println();
//			
			
			int n= 0;
			int k= a[i].length-1;
			
			while(n<k) {
				int temp = a[i][n];
				a[i][n]=a[i][k];
				a[i][k]= temp;
				
				n++;
				k--;
			}
			
			for (int j = 0; j < a[i].length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
	}
}
