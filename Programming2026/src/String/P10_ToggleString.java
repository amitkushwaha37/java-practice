package String;

public class P10_ToggleString {

	public static void main(String[] args) {
		String s = "Hello World";
		
		String rev="";
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i)>='a' && s.charAt(i) <='z' ) {
				rev=rev + (char)(s.charAt(i) - 32);
			}else if(s.charAt(i)>='A' && s.charAt(i) <='Z') {
				rev=rev + (char)(s.charAt(i) + 32);
			}else if(s.charAt(i) == ' ') {
				rev= rev + s.charAt(i);
			}
		}
		System.out.println(rev);
		
		

	}

}
