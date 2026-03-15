package String;

import java.util.Arrays;

//Display unique character from the string

public class P17_UniqueCharacterInString {

	public static void main(String[] args) {
		String s = "elephant";
		boolean b[]  = new boolean[s.length()];
		System.out.println(Arrays.toString(b));
		for (int i = 0; i < s.length(); i++) {
			if(b[i] == false) {
				System.out.println(Arrays.toString(b));
				int count = 1;
				for (int j = i+1; j < s.length(); j++) {
					if(s.charAt(i) == s.charAt(j)) {
						count++;
						b[j] = true;
					}
				}
				
				if(count == 1) {
					System.out.println(s.charAt(i) + " " + count);
				}
			}
		
		}
	}
}
