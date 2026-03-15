package Arrays;

public class P36_ReverseEachRowOfMatrix {

	public static void main(String[] args) {
		int a[][] = {{1,2,3,},{4,5,6},{7,8,9}};
		
		for (int i = 0; i < a.length; i++) {
			int x = 0;
			int y = a[i].length-1;
			
			while(x < y) {
				int temp = a[i][x];
				a[i][x] = a[i][y];
				a[i][y] = temp;
				x++;
				y--;
			}
			for (int j = 0; j < a[i].length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
	}
}
