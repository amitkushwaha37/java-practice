package Arrays;

public class P38_SumOfRightDigonal {
	public static void main(String[] args) {
		int a[][] = {{1,2,3,4},{4,5,6,5},{7,8,9,7},{7,8,9,2}};
		
		int sum = 0;
		int j = a.length-1;
		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i][j];
			j--;
			
		}
		System.out.println(sum);
	}
}
