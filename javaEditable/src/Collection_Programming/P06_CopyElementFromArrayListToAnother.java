package Collection_Programming;

import java.util.ArrayList;

public class P06_CopyElementFromArrayListToAnother {

	public static void main(String[] args) {
		ArrayList<Object> a = new ArrayList<Object>();
		
		a.add('s');
		a.add("sumit");
    	a.add(1);
        a.add(false);
        a.add(0);
        a.add(null);
        a.add(1);
        System.out.println("Original List: " + a);

        // Creating the destination ArrayList
		ArrayList<Object> destination = new ArrayList<Object>();
        
		// Copying elements from source to destination
		destination.addAll(a);
		System.out.println("Destination: " + destination);
	}

}
