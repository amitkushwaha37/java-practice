package String;

public class P04_VowelsOfString {

	public static void main(String[] args) {
		String s = "encyclopedia";
		
		String sum="";
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' ||s.charAt(i)=='u') {
				//System.out.print(s.charAt(i) + "");
				sum= sum + s.charAt(i);
			}
		}
		System.out.println(sum);

	}

}
