package Collection_Programming;

import java.util.HashMap;

public class P04_HashMap {

	public static void main(String[] args) {
		HashMap<String, Integer> myHashMap = new HashMap<>();
		 // Adding key-value pairs to the HashMap
        myHashMap.put("Alice", 25);
        myHashMap.put("Bob", 30);
        myHashMap.put("Charlie", 28);
        
        //if it exists or not
        boolean res = myHashMap.containsKey("Bob");
        System.out.println(res);
        
        //removing key-Value pair
        myHashMap.remove("Alice", 25);
        System.out.println(myHashMap);
        
        
        // Checking if a key exists in the HashMap
        String keyToCheck = "Bob";
        
        if(myHashMap.containsKey(keyToCheck)) {
        	System.out.println("key:Bob, " +"Exist with valus: "+ myHashMap.get(keyToCheck)  );
        }else {
        	System.out.println("key: Bob" + "does not exist in the hashamp");
        }
	}
}
