package Collection_Programming;

import java.util.ArrayList;

public class P01_ArrayList {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();
		al.add(2);
		al.add(3);
		al.add(4);
		al.add(5);
		al.add(6);
		al.add(7);
		al.add(8);
		
		System.out.println(al);
       boolean b = al.contains(6);
       System.out.println(b);
		
		al.remove(al.indexOf(7));
		al.remove(Integer.valueOf(6));
 
		System.out.println(al);
		
		al.forEach(System.out::println);


	}

}
