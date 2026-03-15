package Collection_Programming;

import java.util.Map;
import java.util.TreeMap;

public class P05_TreeMap {

	public static void main(String[] args) {
		
		TreeMap<String,Integer> t= new TreeMap<String, Integer>();
		
		t.put("Alice", 25);
		t.put("Bob", 30);
		t.put("Charlie", 28);
		
		System.out.println(t);
		System.out.println(t.descendingMap());
		System.out.println(t.descendingKeySet());
		
		for(Map.Entry<String, Integer> tq : t.descendingMap().entrySet()) {
			System.out.println(tq.getKey() + " = " +tq.getValue());
		}
		
		String key="Alice";
		
		if(t.containsKey(key)) {
			System.out.println(t.get(key));
		}
		if(t.containsValue(30)) {
			System.out.println(t.containsValue(30));
		}

	}

}
