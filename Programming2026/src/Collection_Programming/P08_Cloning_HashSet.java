package Collection_Programming;

import java.util.HashSet;

public class P08_Cloning_HashSet {

	public static void main(String[] args) {
		
		HashSet<Object> a= new HashSet<>();
		a.add("amit");
		a.add(1);
		a.add('2');
		a.add('d');
		a.add(null);
		a.add('d');
		
		HashSet<Object> b = new HashSet<Object>(a);
		System.out.println(b);
		
		HashSet<Object> bt = (HashSet<Object>)a.clone();
		System.out.println(bt);

	}

}
