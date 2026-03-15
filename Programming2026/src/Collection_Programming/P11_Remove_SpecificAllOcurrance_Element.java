package Collection_Programming;

import java.util.ArrayList;

public class P11_Remove_SpecificAllOcurrance_Element {

	public static void main(String[] args) {
		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add(1);
		a.add(2);
		a.add(2);
		a.add(2);
		a.add(3);
		a.add(3);
		a.add(3);
		a.add(4);
		a.add(4);

		for (int i = a.size()-1; i >=1; i--) {
			if(a.get(i).equals(a.get(i-1))) {
				a.remove(i);
			}
		}
		System.out.println(a);
	}

}
