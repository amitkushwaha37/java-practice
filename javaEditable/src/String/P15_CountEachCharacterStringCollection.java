package String;
// count the occurrence of the character in the string using collection 

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class P15_CountEachCharacterStringCollection {

	public static void main(String[] args) {
		String s = "11228894455";
		
		Map<Character,Integer> map = new LinkedHashMap<>();
		
		
		for (int i = 0; i < s.length(); i++) {
			
			char ch = s.charAt(i);
			
			if(map.containsKey(ch)) { 
				int count = map.get(ch);
				map.put(ch, count+1);
			}else {
				map.put(ch, 1);
			}
		}
		
		System.out.println(map.entrySet());
	//	m=1, a=4, h=1, r=2, s=1, t=1          // [m=1, a=4, h=1, r=2, s=1, t=1]
		for (Map.Entry<Character, Integer> each : map.entrySet()) {
			System.out.println(each.getKey() + " " + each.getValue());
		}
		
	}

}
