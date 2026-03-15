package iterator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;

public class iterator {

	public static void main(String[] args) {
		
		HashSet<Object> h = new HashSet<Object>();
		h.add('s');
		h.add(null);
		h.add("sumit");
		h.add(0);
		h.add(false);
		h.add(2.0);
		
		System.out.println(h);
		
		ArrayList<Object> ag= new ArrayList<Object>(h);
		System.out.println(ag);
		
		ListIterator e = ag.listIterator();
		while(e.hasNext()) {
			Object ob= e.next();
			System.out.println(ob);
		}
		
		
		
		
		
		
	}

}
