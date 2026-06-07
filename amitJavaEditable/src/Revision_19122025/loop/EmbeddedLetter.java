package Revision_19122025.loop;

import java.util.Arrays;

public class EmbeddedLetter {

	public static void main(String[] args) {
		
		String str = "is1 Thi0s T3est 2a";
		String[] sp = str.split(" ");
		String[] res= new String[sp.length];
		
		System.out.println(Arrays.toString(sp));
		
		for(String sd:sp) {
			for(char sq:sd.toCharArray()) {
				
				if(Character.isDigit(sq)) {
					
				int pos=	sq-'0';
				//Converts the character into a String.
				res[pos] = sd.replace(String.valueOf(sq), "");
				}
				
				
			}
		}
		
	String result=	String.join(" ", res);
	System.out.println(result);
		
	}

}
