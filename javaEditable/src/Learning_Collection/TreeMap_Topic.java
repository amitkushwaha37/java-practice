package Learning_Collection;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.UUID;

public class TreeMap_Topic {
	public static void main(String[] args) {
		
		
//		1. Write a Java program to associate the specified value with the specified key in a Tree Map.
		TreeMap<Integer, String> treeMap = new TreeMap<Integer, String>();
		treeMap.put(1, "Sumit"); //→ A normal String.
		treeMap.put(2, String.valueOf('S')); //→ Character converted to String.
		treeMap.put(3, String.valueOf(100)); //→ Integer converted to String.
		treeMap.put(4, String.valueOf(99.99)); //→ Double converted to String.
		treeMap.put(5, String.valueOf(true)); //→ Boolean converted to String.
		treeMap.put(6, Arrays.toString(new int[]{1, 2, 3})); //→ Array represented as String.
		treeMap.put(7, new Date().toString());// → Date converted to String.
		treeMap.put(8, UUID.randomUUID().toString()); //→ Random UUID as a String.
		treeMap.put(9, new Object().toString());// → Generic Object's toString() representation.
		
//		System.out.println(treeMap);
//		for(Map.Entry<Integer, String> x : treeMap.entrySet() ) {
//			System.out.println(x.getKey() + " " + x.getValue());
//		}
		
//		2. Write a Java program to copy Tree Map's content to another Tree Map.
//		TreeMap<Integer, String> treeMap2 = new TreeMap<Integer, String>();
//		treeMap2.putAll(treeMap);
//		System.out.println(treeMap2);
		
//		3. Write a Java program to search for a key in a Tree Map.
//		System.out.println(treeMap.containsKey(1));
		
//		4. Write a Java program to search for a value in a Tree Map.
//		System.out.println(treeMap.containsValue("Sumit"));
		
//		5. Write a Java program to get all keys from a Tree Map.
//		Set<Integer> set = treeMap.keySet();
//		for (Integer integer : set) {
//			System.out.println(integer);
//		}
		
//		6. Write a Java program to delete all elements from a Tree Map.
//		treeMap.clear();
//		System.out.println(treeMap);
		
//		7. Write a Java program to sort keys in a Tree Map by using a comparator.
		//Answer is bellow for this with overriden method 
//		SortMap sortMap = new SortMap();
//		TreeMap<String, String> treeMap2 = new TreeMap<String, String>(sortMap);
//		treeMap2.put("C2", "Red");
//		treeMap2.put("C4", "Green");
//		treeMap2.put("C3", "Black");
//		treeMap2.put("C1", "White"); 
//		  System.out.println(treeMap2); 

//		8. Write a Java program to get a key-value mapping associated with the greatest key and the least key in a map.
//		System.out.println(treeMap);
//		System.out.println(treeMap.firstEntry());
//		System.out.println(treeMap.lastEntry());
		
//		9. Write a Java program to get the first (lowest) key and the last (highest) key currently in a map.
//		System.out.println(treeMap.firstKey());
//		System.out.println(treeMap.lastKey());
		
//		10. Write a Java program to get a reverse order view of the keys contained in a given map.
//		System.out.println(treeMap.descendingKeySet());
		
//		11. Write a Java program to get a key-value mapping associated with the greatest key less than or equal to the given key.
//		System.out.println(treeMap.floorEntry(10));
		
//		12. Write a Java program to get the greatest key less than or equal to the given key.
//		System.out.println(treeMap.floorKey(10));
		
//		13. Write a Java program to get the portion of a map whose keys are strictly less than a given key.
//		System.out.println(treeMap.headMap(5));
		
//		14. Write a Java program to get the portion of this map whose keys are less than (or equal to, if inclusive is true) a given key.
//		System.out.println(treeMap.headMap(5, true));
//		System.out.println(treeMap.headMap(5, false));
		
//		15. Write a Java program to get the least key strictly greater than the given key. Return null if there is no such key.
//		System.out.println(treeMap.higherEntry(1)); // this prints the one higher key 
//		System.out.println(treeMap.higherEntry(8));// this prints 9 (Higher than the input)
//		System.out.println(treeMap.higherEntry(9));// this prints null (Cuz no further input)

//		16. Write a Java program to get a key-value mapping associated with the greatest key strictly less than the given key. Return null if there is no such key.
//		System.out.println(treeMap.lowerEntry(10));

//		17. Write a Java program to get the greatest key strictly less than the given key. Return null if there is no such key.
//		System.out.println(treeMap.lowerKey(1));
		
//		18. Write a Java program to get a NavigableSet view of keys in a map.
//		System.out.println(treeMap.navigableKeySet());
		
//		19. Write a Java program to remove and get a key-value mapping associated with the least key in a map.
//		System.out.println(treeMap.pollFirstEntry());// treeMap is default sorted and this prints the least mapping in map
//		System.out.println(treeMap); // so the remove mapping element will not be available in this treeMap

//		20. Write a Java program to remove and get a key-value mapping associated with the greatest key in this map.
//		System.out.println(treeMap.pollLastEntry());// this will remove and print the greatest key 
		
//		21. Write a Java program to get the portion of a map whose keys range from a given key (inclusive) to another key (exclusive).
//		SortedMap<Integer, String> sortedMap = new TreeMap<Integer, String>();
//		sortedMap = treeMap.subMap(5, true, 9, false);
//		System.out.println(sortedMap); // true means it will check the given input and print it too and false means opposite of it
		
//		22. Write a Java program to get the portion of a map whose keys range from a given key to another key.
//		SortedMap<Integer, String> sortedMap2 = new TreeMap<Integer, String>();
//		sortedMap2 = treeMap.subMap(5, true, 9, true);
//		System.out.println(sortedMap2);
		
//		23. Write a Java program to get a portion of a map whose keys are greater than or equal to a given key.
//		System.out.println(treeMap.tailMap(5));//it will print the current input plus greater input too
		
//		24. Write a Java program to get a portion of a map whose keys are greater than a given key.
//		System.out.println(treeMap.tailMap(5, false));
		
//		25. Write a Java program to get a key-value mapping associated with the least key greater than or equal to the given key. Return null if there is no such key.
		//this is perfect example for this question for least key or greater or null if not present in both
//		System.out.println(treeMap.ceilingEntry(0)); 
//		System.out.println(treeMap.ceilingEntry(1));
//		System.out.println(treeMap.ceilingEntry(10));

		
//		26. Write a Java program to get the least key greater than or equal to the given key. Returns null if there is no such key.
//		System.out.println(treeMap.ceilingKey(0));
//		System.out.println(treeMap.ceilingKey(1));
//		System.out.println(treeMap.ceilingKey(10));

	}
}

//Answer for 7th
//class SortMap implements Comparator<String>{
//	@Override
//	public int compare(String str_1, String str_2) {
//		return str_1.compareTo(str_2);
//	}
//}
