package Patterns;

public class Practices {
 
	public static void main(String[] args) {
	   
		int n= 7;
		
		for(int i = 1; i<=n; i++) {      // for outer and to display row
      
			for(int j= 1; j<=n-i; j++) {    // for space adjusting
				 System.out.print(" ");
			}
			for(int j = 1 ; j<=n ; j++) {
				if (i==j || j==1 || i ==n ) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
				
			}
			
			System.out.println();
			
		}
	}
	
}
