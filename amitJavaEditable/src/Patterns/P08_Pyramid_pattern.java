package Patterns;

public class P08_Pyramid_pattern {

	public static void main (String [] args){
		
		int row = 4;
		int col = 2 * row - 1;
		for (int i = 1; i <=row; i++) {
			for (int j = 1; j <=col; j++) {
				
				if(i == row || i+j == row +1 || j - i == row -1) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}