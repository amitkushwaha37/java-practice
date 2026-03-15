package String;

//reversing the string

public class P02_Reverse_String {

	public static void main(String[] args) {
		
		String s = "Pizza";
		String rev = "";
		
		for (int i = s.length() - 1; i >=0; i--) {
			rev = rev + s.charAt(i);
		}
		System.out.println(rev);
	}
}
