package Revision_19122025.loop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class test3 {

	public static void main(String[] args) {

	    List<Integer> listL =
	        new ArrayList<>(Arrays.asList(1,2,3,4,5));
	    listL.add(6);        // works
	    System.out.println(listL);

	    List<Integer> list =
	        Arrays.asList(10,20,30,40,50);
	    list.set(0, 99);    // works
	    // list.add(60);    // ❌ exception
	    System.out.println(list);
	}


}
