package Collection_Programming;

import java.util.Iterator;
import java.util.HashSet;
import java.util.Set;

public class P02_HashSet {

	public static void main(String[] args) {
		
		Set a = new HashSet();
		
		a.add('s');
		a.add("sumit");
    	a.add(1);
        a.add(false);
        a.add(0);
        a.add(null);
        a.add(1); // Duplicate are not allowed
        
        
        a.remove("sumit");
        System.out.println(a);
        
        // Iterating using an enhanced for loop
		for (Object o : a) {
			System.out.println(o);
		}
		System.out.println("----------------------");
		
        // Iterating using an Iterator
		Iterator<Object> iterator = a.iterator();
		while(iterator.hasNext()) {
			Object element = iterator.next();
			System.out.println(element);
		}
		
		//size of an HashSet
		System.out.println("Size of LinkedList: " + a.size());
	}
}

