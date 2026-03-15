package JavaRevision;

import java.util.ArrayList;
import java.util.ListIterator;

public class P02_Iterator_ListIterator2 {

	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(10);
		a.add(99);
		a.add(10);
		a.add(99);
		a.add(20);
		a.add(99);
		
		ListIterator i = a.listIterator();
		while(i.hasPrevious()) {
			Object o = i.next();
			if(o.equals(99)) {
				i.remove();
			}
		}
		System.out.println(a);
		
	}
	
}
