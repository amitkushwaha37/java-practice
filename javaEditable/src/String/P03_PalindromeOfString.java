package String;

public class P03_PalindromeOfString {

	public static void main(String[] args) {
		String s = "pizzip";
		String rev = "";
		
		for (int i = s.length()-1; i>=0; i--) {
			rev = rev + s.charAt(i);
		}
		if(rev.equals(s)) {
			System.out.println("is palindrome");
		}else {
			System.out.println("is not palindrome");
		}
	}
}
