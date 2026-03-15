package String;

//Check if the String is panagram or not using collection( ie. set for avoid dublicates)

import java.util.Set;
import java.util.HashSet;


public class P13_CheckIfPanagramUsingCollection {

	public static void main(String[] args) {
		String s = "waltz, bad nymph, for quick jigs vex.";
		s = s.toLowerCase();
		
		Set<Character> a = new HashSet<Character>();
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i) >= 'a' && s.charAt(i) <='z') {
				a.add(s.charAt(i));
			}
		}
		if(a.size() == 26) {
			System.out.println("it is a panagram");
		}else {
			System.out.println("it is not a panagram");
		}
	}

}
