package Patterns;

public class P14_Filled_Pyramid {

	public static void main(String[] args) {
		int n = 7;
		
		for (int i = 1; i <=n; i++) // for row
		{
			for (int j = 1; j <= n-i; j++) // for spaces
			{
				System.out.print("s");
			}
			for (int j = 1; j <=n; j++) {
				
				if(i >=j) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}

}
