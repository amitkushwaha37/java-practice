package Collection_Programming;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class P10_CompareTwoHasMaps_inTwoWays {

	public static void main(String[] args) {
		
		HashMap<String, Integer> h1 = new HashMap<String, Integer>();
		HashMap<String, Integer> h2 = new HashMap<String, Integer>();

		h1.put("Alice", 25);
        h1.put("Bob", 30);
        h1.put("Charlie", 28);

        // Adding key-value pairs to the second HashMap (same as the first one)
        h2.put("Alice", 25);
        h2.put("Bob", 30);
        h2.put("Charlie", 28);
        
        boolean b = h1.equals(h2);
        System.out.println(b);
        
        boolean bv = h1.keySet().equals(h2.keySet());
        System.out.println(bv);
        
        boolean bx = h1.values().equals(h2.values());
        System.out.println(bx);
        
        
        boolean isequal = compare(h1,h2);
        if(isequal) {
        	System.out.println("Its equal");
        }else {
        	System.out.println("Its not equal");
        }
	}

	private static boolean compare(HashMap<String, Integer> h1, HashMap<String, Integer> h2) {
		if(h1.size() != h2.size()) {
		
		return false;
		}
		for (Map.Entry<String, Integer> m : h1.entrySet()) {
			String key = m.getKey();
			System.out.println();
			System.out.println(key);
			Integer value1 = m.getValue();
			System.out.println();
			System.out.println(value1);
			Integer value2 = h2.get(key);
			System.out.println();
			System.out.println(value2);
			if(value2 == null || !value2.equals(value1)) {
				return false;
			}
			System.out.println();
			System.out.println(value1+ " "+ value2);
		}
		return true;
	}

}
