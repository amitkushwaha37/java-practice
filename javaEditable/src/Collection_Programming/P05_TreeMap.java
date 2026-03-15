package Collection_Programming;

import java.util.TreeMap;
import java.util.Map;

public class P05_TreeMap {

	public static void main(String[] args) {
		TreeMap<String, Integer> treeMap = new TreeMap<>();
		// Adding key-value pairs to the HashMap
		treeMap.put("Alice", 25);
		treeMap.put("Bob", 30);
		treeMap.put("Charlie", 28);
		
		System.out.println("Element in treemap: "+ treeMap);
		System.out.println("---------------------");
		
		 // Iterating through the TreeMap in reverse order
        System.out.println("TreeMap Elements (Original Order):");
		for (Map.Entry<String,Integer> m : treeMap.entrySet()) {
			System.out.println(m.getKey() +" " + m.getValue());
		}
		
		System.out.println("----------------");
		//Normal Reverse of the element
		System.out.println("Descending Element:"+treeMap.descendingMap());
		
        // Iterating through the TreeMap in reverse order
		System.out.println("TreeMap Elements (Reverse Order):");
		for (Map.Entry<String,Integer> m : treeMap.descendingMap().entrySet()) {
			System.out.println(m.getKey() + " " + m.getValue());
		}
		
		System.out.println("--------------------");
		
		//checking value if exist or not
		int valueToCheck = 30;
		
		if(treeMap.containsValue(valueToCheck)) {
			System.out.println("value:" + valueToCheck + " exist for the treemap");
		}else {
			System.out.println("value " + valueToCheck + "does not exist in the treemap");
		}
		
		//checking if key exist or not
		String keyCheck = "Alice";
		if(treeMap.containsKey(keyCheck)) {
			System.out.println("key:" + keyCheck + " exixt with the value:" + treeMap.get(keyCheck));
		}else {
			System.out.println("key:" + keyCheck + "does not exist");
		}
	}

}
