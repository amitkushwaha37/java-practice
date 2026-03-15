package Patterns;

public class P07_Outer_Left_Diagonal {

	public static void main (String []args) {
		
		int n =7;
		for(int r =0 ; r<=n ; r++) {
			
			for(int c= 0; c<=n ; c++) {
				if(c == 0 || c==r || r==n) {
					System.out.print("*  ");
				}
				else {
					System.out.print("   ");
				}
			}
			
			System.out.println();
		}
	}
}
