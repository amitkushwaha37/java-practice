package String;

public class P05_RemoveSpacesFromString {

	public static void main(String[] args) {
		String input = "today is thursday";
		
		String sp="";
		
	for (int i = 0; i < input.length(); i++) {
		
		if(input.charAt(i)!=' ') {
			sp=sp+ input.charAt(i);
		}
	}
	System.out.println(sp);

	}

}
