package String;

//check if the string is Panagram(ie. string containing all the 26 character)
//without using collection

public class P12_CheckIfPanagramWithoutCollection {

	public static void main(String[] args) {
		String s = "waltz, bad nymph, for quick jigs vex.";
		
		String p =s.toLowerCase();
		boolean [] b = new boolean[26];
		int count=0;

		for (int i = 0; i < p.length(); i++) {
			
			if(p.charAt(i)>='a'  && p.charAt(i)<='z') {
				int x= s.charAt(i) - 97;
				b[x]=true;
			}
		}
		for (int i = 0; i < b.length; i++) {
			if(b[i] == true) {
				count++;
			}
		}
		if(count==26) {
			System.out.println("panagram");
		}else {
			System.out.println("not a panagram");
		}
		
	}

}
