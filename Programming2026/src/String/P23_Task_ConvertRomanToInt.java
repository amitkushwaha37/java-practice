package String;

import java.util.HashMap;
import java.util.Map;

public class P23_Task_ConvertRomanToInt {

	public static void main(String[] args) {
		String s = "CM";
		//V,X,L,C,D,M
		s=s.replace("IV", "IIII");
		s=s.replace("IX", "VIIII");
		s=s.replace("XL", "XXXX");
		s=s.replace("XC", "LXXXX");
		s=s.replace("CD", "CCCC");
		s=s.replace("CM", "DCCCC");
		
		int rom = roman(s);
		System.out.println(rom);
	}

	private static int roman(String s) {
		
		Map<Character,Integer> roman = new HashMap<>();
		
		roman.put('I', 1);
		roman.put('V', 5);
		roman.put('X', 10);
		roman.put('L', 50);
		roman.put('C', 100);
		roman.put('D', 500);
		roman.put('M', 1000);
		
		int sum=0;
		for (int i = 0; i < s.length(); i++) {
			char c=s.charAt(i);
			sum=sum + roman.get(c);
			System.out.println(c + " = " + roman.get(c));
			
		}
		
		return sum;
	}

}
