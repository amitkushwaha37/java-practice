package String;

//remove spaces form the String

public class P05_RemoveSpacesFromString {

	public static void main(String[] args) {
		String input = "today is thursday";
		String res = "";
		
		for (int i = 0; i < input.length(); i++) {
			if(input.charAt(i) != ' ') {
				res = res + input.charAt(i);
			}
		}
		System.out.print(res);
	}
}
