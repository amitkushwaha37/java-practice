package String;

import java.util.HashMap;
import java.util.Map;

public class P23_Task_ConvertRomanToInt {

	public static void main(String[] args) {
		String s = "MCMDCDCXCXLIV";
		
		s = s.replace("IV", "IIII");
		s = s.replace("IX", "VIIII");
		s = s.replace("XL", "XXXX");
		s = s.replace("XC", "LXXXX");
		s = s.replace("CD", "CCCC");
		s = s.replace("CM", "DCCCC");
		
		System.out.println(s);
		int res = convertToRoman(s);
		
		System.out.println("Integer Number:" + res);
		
	}
	public static int convertToRoman(String s) {
		
		Map<Character, Integer> roman = new HashMap<>();
		roman.put('I', 1);
		roman.put('V', 5);
		roman.put('X', 10);
		roman.put('L', 50);
		roman.put('C', 100);
		roman.put('D', 500);
		roman.put('M', 1000);
		
		int sum = 0;
		
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			System.out.println("value of ch "+ch);
			sum = sum + roman.get(ch);
			System.out.println("get "+roman.get(ch));
		}
		return sum;
	}
}
