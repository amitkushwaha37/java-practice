package Learning_Collection;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class List_Topic {
	
	public static void main(String[] args) {
		
		// How to remove duplicates from an ArrayList?
		List<Integer> list = new ArrayList<Integer>(Arrays.asList(2, 5, 3, 1, 4, 4));
//		
//		List<Integer> List2 = new ArrayList<Integer>(new HashSet<Integer>(list));
		
		
//		How to sort an ArrayList in ascending order?
//		Collections.sort(list);
//		System.out.println(list);
		
		
//		How to sort an ArrayList in descending order?
//		Collections.sort(list, Collections.reverseOrder());
//		System.out.println(list);
		
//		How to iterate over an ArrayList using different approaches?
//		1st Way
//		for (Integer integer : list) {
//			System.out.println(integer);
//		}
//		2nd Way
//		list.forEach(System.out::println);
		
//		How to replace an element in an ArrayList?
//		list.set(1, 10);
//		System.out.println(list);
		
//		How to check if an ArrayList contains a specific element?
//		Boolean b = list.contains(1);
//		System.out.println(b);
		
		
//		How to create an immutable List in Java?
//		List<String> list2 = List.of("s", "U" , "m", "I");
//		list2.remove(1);
//		System.out.println(list2);
		
//		Iterator<Integer> iterator = list.iterator();
//		while(iterator.hasNext()) {
//			System.out.println(iterator.next());
//		}	
		
		
	    List<String> color = new ArrayList<String>(Arrays.asList("red", "blue", "green"));
	    List<String> color2 = new ArrayList<String>(Arrays.asList("Sumit", "Amit", "Vinod"));

//	    ArrayList<String> clone = new ArrayList<String>(color);
	    
//	    clone.ensureCapacity(6);
//	    clone.add("yellow");
//	    
//	    clone.set(3, "violet");
//	    
//	    for(int i = 0; i< clone.size(); i++) {
//	    	System.out.println(clone.get(i));
//	    }
	    
	    //Copying the element from one to another
	    Collections.copy(color, color2);
	    System.out.println(color2);
	   	    
	   
	    

	    
	    
	}
}
