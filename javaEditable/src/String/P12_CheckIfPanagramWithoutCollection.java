package String;

//check if the string is Panagram(ie. string containing all the 26 character)
//without using collection

public class P12_CheckIfPanagramWithoutCollection {

	public static void main(String[] args) {
		String s = "waltz, bad nymph, for quick jigs vex.";
		s =s.toLowerCase();
	//arrays of boolean will be by default false eg. [false,false,false,....]
		boolean [] b = new boolean[26];
		int count= 0;

		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i)>='a' && s.charAt(i)<='z') {
	//difference between ASCII value of 'a' and iteration character of string s 
				int x = s.charAt(i) - 97; //eg.'w' = 119 - 97 =22;
		// true will be placed at 22th index --> eg for just 'w' character
				b[x] = true;
			}
		}
		for (int i = 0; i < b.length; i++) {
			if(b[i] == true) {
				count++;
			}
		}
		if(count == 26) {
			System.out.println("it is panagram");
		}else {
			System.out.println("its is not a panagram");
		}
	}

}
