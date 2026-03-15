package Pattern;

public class P03_plus_pattern {

	public static void main(String[] args) {
		
		int n = 9;
		int mid = (n+1)/2;
		
		
		for (int i = 1; i <=n; i++) {
			for (int j = 1; j <=n; j++) {
				if (i==mid || j==mid) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}

	}

}
