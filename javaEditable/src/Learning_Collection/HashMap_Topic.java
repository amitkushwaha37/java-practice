package Learning_Collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMap_Topic {
	public static void main(String[] args) {
		
//		1. Write a Java program to associate the specified value with the specified key in a HashMap.
		HashMap<Integer, String> hashMap = new HashMap<Integer, String>(Map.of(1, "Red", 2, "Blue", 3, "Green", 4, "Violet", 5, "Indigo"));
//		System.out.println(hashMap);
//		for(Map.Entry x : hashMap.entrySet() ) {
//			System.out.println(x.getKey() + " " + x.getValue());
//		}
		
//		2. Write a Java program to count the number of key-value (size) mappings in a map.
//		System.out.println(hashMap.size());
		
//		3. Write a Java program to copy all mappings from the specified map to another map.
//		HashMap<Integer, String> hashMap2 = new HashMap<Integer, String>();
//		hashMap2.putAll(hashMap);
//		System.out.println(hashMap2);
//		
//		4. Write a Java program to remove all mappings from a map.
//		hashMap.clear();
//		System.out.println(hashMap);
		
//		5. Write a Java program to check whether a map contains key-value mappings (empty) or not.
//		System.out.println(hashMap.isEmpty());
//		hashMap.clear();
//		System.out.println(hashMap.isEmpty());
		
//		6. Write a Java program to get a shallow copy of a HashMap instance.
//		HashMap<Integer, String> hashMap2 = new HashMap<Integer, String>();
//		hashMap2 = (HashMap)hashMap.clone();
//		System.out.println(hashMap2);
		
//		7. Write a Java program to test if a map contains a mapping for the specified key.
//		if(hashMap.containsKey(1)) {
//			System.out.println(hashMap.get(1));
//		}else {
//			System.out.println("No");
//		}
		
//		8. Write a Java program to test if a map contains a mapping for the specified value.
//		if(hashMap.containsValue("Sumit")) {
//			System.out.println("Yes");
//		}else {
//			System.out.println("No");
//		}
		
//		9. Write a Java program to create a set view of the mappings contained in a map.
//		Set set= hashMap.entrySet();
//		System.out.println(set);
		
//		10. Write a Java program to get the value of a specified key in a map.
//		System.out.println((String)hashMap.get(1));
		
//		11. Write a Java program to get a set view of the keys contained in this map.
//		Set set2 = hashMap.keySet();
//		System.out.println(set2);
		
//		12. Write a Java program to get a collection view of the values contained in this map.
		System.out.println(hashMap.values());
	}
}
