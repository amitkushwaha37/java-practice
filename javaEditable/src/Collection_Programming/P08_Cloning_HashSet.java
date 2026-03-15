package Collection_Programming;

import java.util.HashSet;
import java.util.Set;

public class P08_Cloning_HashSet {

	public static void main(String[] args) {
		HashSet a = new HashSet();
		
		a.add('s');
		a.add("sumit");
    	a.add(1);
        a.add(false);
        a.add(0);
        a.add(null);
        a.add(1); // Duplicate are not allowed
        
        //Using clone() method
        HashSet<Object> clone1 =(HashSet<Object>)a.clone();
        System.out.println(clone1);
        
        System.out.println("-----------------");
        
        //Creating Another HashSet and adding all element
        HashSet<Object> clone2 = new HashSet<Object>(a);
        System.out.println(clone2);
	}

}
