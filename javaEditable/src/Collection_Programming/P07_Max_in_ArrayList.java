package Collection_Programming;

import java.util.ArrayList;
import java.util.Collections;

public class P07_Max_in_ArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(5);
        numbers.add(8);
        numbers.add(15);
        numbers.add(3);
        
        Integer max = Collections.max(numbers);
        System.out.println(max);
        
        System.out.println(numbers);
        
        Integer []a = numbers.toArray(new Integer[0]);
        
        for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
	}

}
