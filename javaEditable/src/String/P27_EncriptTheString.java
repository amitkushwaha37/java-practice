package String;

import java.util.Arrays;

// convert the vowels of 1st word into %
// convert the consonant of 2nd word into #
// convert the 3rd word into upperCase
// repeat above logic after every 3 word of given string

public class P27_EncriptTheString {

	public static void main(String[] args) {
		String s = "Meet me at the clock tower";
		String []a = s.split(" ");
		System.out.println(Arrays.toString(a));
		for (int i = 0; i < a.length; i++) {
			int x = i % 3;//the remainder for further iteration of (i) will be 0,1,2,0,1,2,0,1,2....
			
			if(x == 0) {
				System.out.print(vowels(a[i]) + " ");
			}else if(x == 1) {
				System.out.print(cons(a[i]) + " ");
			} else {
				System.out.print(a[i].toUpperCase()+ " ");
			}
				
		}
	}
	public static String vowels(String s) {
		char[]ch = s.toCharArray();
		
		for (int i = 0; i < ch.length; i++) {
			if(ch[i] >='A' && ch[i] <='Z' || ch[i] >='a' && ch[i] <='z' ) {
				if(ch[i]  == 'a' || ch[i]  == 'e' || ch[i]  == 'i' || ch[i]  == 'o' || ch[i]  == 'u' ||
					ch[i]  == 'A' || ch[i]  == 'E' || ch[i]  == 'I' || ch[i]  == 'O' || ch[i]  == 'U') {
						ch[i] = '%';
				}
			}
			
		}
		String res1 = new String(ch);
		return res1;
	}
		public static String cons(String s) {
			char []ch = s.toCharArray();
			
			for (int i = 0; i < ch.length; i++) {
				if(ch[i] >='A' && ch[i] <='Z' || ch[i] >='a' && ch[i] <='z' ) {
					if(ch[i]  != 'a' && ch[i]  != 'e' && ch[i]  != 'i' && ch[i]  != 'o' && ch[i]  != 'u' &&
						ch[i]  != 'A' && ch[i]  != 'E' && ch[i]  != 'I' && ch[i]  != 'O' && ch[i]  != 'U') {
								ch[i] ='#';
					}
				}
			}
		String res2 = new String(ch);
		return res2;
	}

}
