package Arrays;

public class P16_ReverseEachElementInArray {

	public static void main(String[] args) {
		int[]a  = {74,641,23,752,841};
		
		for(int i = 0;i < a.length;i++) {
			int rev= 0;
			while(a[i] != 0) {
				int digit = a[i] % 10;
				rev = rev * 10 + digit;
			//	System.out.println(rev + " rev");
				a[i] = a[i]/10;
			}
			a[i] = rev;
		}
		for(int i = 0;i<a.length;i++) {
			System.out.print(a[i] + " ");
		}
	}
}

