package Arrays;

public class P24_PalindromeArray {

	public static void main(String[] args) {
		
		int a[] = {5, 8, 4, 8, 5};
		
		int s=0;
		int e= a.length-1;
		
		boolean b= true;
		
		while(s<e) {
			if(a[s]!=a[e]) {
				b=false;
				break;
			}
			s++;
			e--;
		}
		if(b) {
			System.out.println("palindrome");
		}else {
			System.out.println("Not Palindrome");
		}
	}

}
