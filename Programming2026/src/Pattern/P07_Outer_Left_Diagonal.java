package Pattern;

public class P07_Outer_Left_Diagonal {

	public static void main(String[] args) {
		int n = 9;
		
		for (int i = 1; i <=n; i++) {
			for (int j = 1; j <=n; j++) {
				if(i==n || j==1 || i==j) {
					System.out.print("* ");
				}else{
					System.out.print("  ");
				}
			}
			System.out.println();
		}

	}

}
