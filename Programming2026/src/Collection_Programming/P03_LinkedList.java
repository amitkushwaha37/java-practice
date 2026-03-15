package Collection_Programming;

import java.util.LinkedList;
import java.util.List;

public class P03_LinkedList {

	public static void main(String[] args) {
		
		LinkedList<String> name = new LinkedList<>();
		name.add("amit");
		name.add("sumit");
		name.add("ak");
		name.add("sk");
		
		name.addFirst("rk");
		name.addLast("nk");
		System.out.println(name);
		
		name.removeFirst();
		name.removeLast();
		System.out.println(name);
		
		System.out.println(name.get(3));
		
		System.out.println(name.isEmpty());
		System.out.println(name.size());
		
		if(name.size()==0) 
			System.out.println("is empty");
		else
			System.out.println("not empty");
	}

}
