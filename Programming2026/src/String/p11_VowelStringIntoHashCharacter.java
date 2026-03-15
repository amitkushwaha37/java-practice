package String;

public class p11_VowelStringIntoHashCharacter {

	public static void main(String[] args) {
		
		String vowels = "amit";
		
		char[]a = vowels.toCharArray();
		
		for (int i = 0; i < a.length; i++) {
			if(a[i]=='a' || a[i]=='e' || a[i]=='i' || a[i]=='e' || a[i]=='u' ) {
				a[i]='#';
			}
			System.out.print(a[i]);
		}
		
	}

}
