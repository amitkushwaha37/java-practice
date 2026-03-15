package String;

//display vowels of string
public class P04_VowelsOfString {

	public static void main(String[] args) {
		String s = "encyclopedia";
		
		String vowels = "";
		
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i) == 'a' || s.charAt(i) == 'e' ||s.charAt(i) == 'i' || s.charAt(i) == 'o' ||s.charAt(i) == 'u' ) {
				
				vowels = vowels + s.charAt(i);
			}
		}
		System.out.print(vowels);
	}
}
