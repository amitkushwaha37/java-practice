package String;

public class P09_LowerCase_into_UpperCase {

	public static void main(String[] args) {
		String s = "sumit";
		String upper = "";
		
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i) >='a' && s.charAt(i) <='z') {
				upper = upper + (char)(s.charAt(i) - 32);
			}else {
				upper = upper + s.charAt(i);
			}
		}
		System.out.println(upper);
	}
}
