package String;

public class P09_LowerCase_into_UpperCase {

	public static void main(String[] args) {
		String s = "sumit";
		String s1 ="AMIT";
		
		System.out.println(s.toUpperCase());
		
		for (int i = 0; i < s.length(); i++) {
			//lower in upper
	         char c = (char) (s.charAt(i) - 32);
	         System.out.print(c );
	         
		}
		System.out.println();
		for (int i = 0; i < s1.length(); i++) {
			char c = (char) (s1.charAt(i) + 32);
			System.out.print( c);
		}

	}

}
