package Collection_Programming;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class P02_HashSet {

	public static void main(String[] args) {
		
		Set i = new HashSet();
		
		i.add(1);
		i.add("Sumit");
		i.add('m');
		i.add(8);
		
		i.remove('m');
		
		for(Object f: i) {
			System.out.println(f);
		}
		
		Iterator<Object> it = i.iterator();
		while(it.hasNext()) {
			Object b=it.next();
			if(b.equals("Sumit")) {
				it.remove();
			}
			System.out.println(b);
		}
		System.out.println("Final Set: " + i);


	}

}
