package String;

import java.util.HashSet;

public class P13_CheckIfPanagramUsingCollection {

	public static void main(String[] args) {
		
		String s = "waltz, bad nymph, for quick jigs vex.";
		
		String q = s.toLowerCase();
		
		HashSet<Character> pana = new HashSet<>();

		for (int i = 0; i < q.length(); i++) {
			if(q.charAt(i) >='a' && q.charAt(i) <='z') {
				
				pana.add(q.charAt(i));
			}
		}
	        if(pana.size()==26) {
	        	System.out.println("panagram");
	        }else {
	        	System.out.println("not a panagram");
	        }
	
		
		
	}

}
