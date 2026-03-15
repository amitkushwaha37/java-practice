package Arrays;

public class P37_SumOfDiagonalOfTheMatrix {

	public static void main(String[] args) {
		int a[][] = {{1,2,3},{4,5,6},{7,8,9}};
		int sum=0;
		int sum1=0;
		//Sum of left diagonal
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				if(i==j) {
					sum = sum + a[i][j];
				}
			}
		}
		System.out.println(sum);
		
		//Sum of right diagonal
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				if(i+j==a[i].length-1) {
					sum1=sum1+a[i][j];
				}
			}
		}
		System.out.println(sum1);

	}

}
