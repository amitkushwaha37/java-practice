package String;

import java.util.LinkedHashMap;
import java.util.Map;

public class P15_CountEachCharacterStringCollection {

	public static void main(String[] args) {
		
		String s = "11228894455";
		
		
		Map<Character, Integer> map= new LinkedHashMap<>();
		
		for (int i = 0; i < s.length(); i++) {
			
			char c = s.charAt(i);
			
			if(map.containsKey(c)) {
				int count = map.get(c);
				map.put(c, count+1);
			}else {
			map.put(c, 1);
			}
		}
		
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " = " + entry.getValue());
		}
		

	}

}
