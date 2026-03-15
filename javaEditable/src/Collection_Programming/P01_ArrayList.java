package Collection_Programming;

import java.util.ArrayList;
import java.util.Collections;

public class P01_ArrayList{
	public static void main(String[] args) {
		ArrayList a = new ArrayList<>();
		a.add("sumit");
    	a.add("2");
        a.add("c");
        a.add(3);
    	a.add("5");
        a.add("6");
        
        boolean exist = a.contains("2");
        System.out.println(exist);
        
        a.remove("6");
        System.out.println("element in arraylist");
        
        
        for(Object element: a) {
        	System.out.println(element);
        }
	
	}
}
