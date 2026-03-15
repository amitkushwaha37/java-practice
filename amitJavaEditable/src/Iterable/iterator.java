package Iterable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iterator {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("amit");
		list.add("sumit");
		
		Iterator<String> iterator =list.iterator();

		while(iterator.hasNext()) {
			String name=iterator.next();
			System.out.println(name);
		}
		
	}

}
