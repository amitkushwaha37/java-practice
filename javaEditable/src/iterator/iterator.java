package iterator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.ListIterator;

public class iterator {

	public static void main(String[] args) {
		HashSet h = new HashSet();
		h.add('s');
		h.add(null);
		h.add("sumit");
		h.add(0);
		h.add(false);
		h.add(2.0);

		System.out.println(h);
		
		ArrayList a = new ArrayList(h);
		ListIterator l = a.listIterator();
		while(l.hasNext()) {
			System.out.println(l.next());
		}
	
	}

}
