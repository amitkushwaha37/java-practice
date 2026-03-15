package String;

import java.util.Arrays;

//convert the vowels of 1st word into %
//convert the consonant of 2nd word into #
//convert the 3rd word into upperCase
//repeat above logic after every 3 word of given string

public class P27_EncriptTheString {

	public static void main(String[] args) {
		String s = "Meet me at the clock tower";
		String[] a = s.split(" ");
		System.out.println(Arrays.toString(a));
		for (int i = 0; i < a.length; i++) {
			
			int x = i % 3;
			
			if(x==0) {
				System.out.print(vowels(a[i]) + " ");
			}else if(x==1) {
				System.out.print(constant(a[i]) + " ");
			}else {
				System.out.print(a[i].toUpperCase()+ " ");
			}
		}
		
	}

	private static String vowels(String v) {
		char [] c =v.toCharArray();
		
		for (int i = 0; i < c.length; i++) {
			if((c[i] >='A' && c[i] <= 'Z' ) || (c[i] >='a' && c[i] <= 'z')) {
				if((c[i]=='A' || c[i]=='E' || c[i]=='I' || c[i]=='O' || c[i]=='U' ) || 
						(c[i]=='a' || c[i]=='e' || c[i]=='i' || c[i]=='o' || c[i]=='u' ) ) {
					c[i]='%';
				}
			}
		}
		String ch = new String(c);
		
		return ch;
	}
	
	private static String constant(String d) {
		char [] c =d.toCharArray();
		
		for (int i = 0; i < c.length; i++) {
			if((c[i] >='A' && c[i] <= 'Z' ) || (c[i] >='a' && c[i] <= 'z')) {
				if((c[i]!='A' || c[i]!='E' || c[i]!='I' || c[i]!='O' || c[i]!='U' ) || 
						(c[i]!='a' || c[i]!='e' || c[i]!='i' || c[i]!='o' || c[i]!='u' ) ) {
					c[i]='#';
				}
			}
		}
		String ch = new String(c);
		
		return ch;


}

}