package Collection_Programming;

import java.util.ArrayList;
import java.util.Collections;

public class P07_Max_in_ArrayList {
 public static void main(String[] args) {
	
	ArrayList<Integer> a = new ArrayList<>();
				a.add(1);
				a.add(5);
				a.add(7);
				a.add(9);
				
				int ab = Collections.max(a);
				System.out.println(ab);
				
				Integer [] av = a.toArray(new Integer[0]);
			for (int i = 0; i < av.length; i++) {
				System.out.println(av[i]);
			}
 }
}
