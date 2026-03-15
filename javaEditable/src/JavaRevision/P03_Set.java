package JavaRevision;

import java.util.HashSet;
import java.util.Iterator;

public class P03_Set {

	public static void main(String[] args) {
		HashSet a = new HashSet();
		a.add(77);
		a.add(77);
		a.add("sumit");
		a.add(10.0);
		a.add(null);
		
		System.out.println(a);
		
		Iterator i = a.iterator();
		while(i.hasNext()) {
			System.out.print(i.next()+ " ");
		}
		System.out.println();
		
		for (Object o : a) {
			System.out.print(o + " ");
		}
	}
	
	
}
