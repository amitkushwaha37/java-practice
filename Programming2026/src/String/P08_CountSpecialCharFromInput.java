package String;

public class P08_CountSpecialCharFromInput {

	public static void main(String[] args) {
		
		String s = "aa@ ^ gf$ ks&";
		
		int count=0;
		
		for (int i = 0; i < s.length(); i++) {
			if(!(s.charAt(i) >= 'A' && s.charAt(i) <= 'Z') && 
					!(s.charAt(i) >= 'a' && s.charAt(i) <= 'z') &&
					!(s.charAt(i) >= '0' && s.charAt(i) <= '9') &&
					   (s.charAt(i) != ' ')) {
				count++;
			}
		}
		System.out.println(count);
	}

}
