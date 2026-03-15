package Collection_Programming;

import java.util.LinkedList;

public class P03_LinkedList {

	public static void main(String[] args) {
		LinkedList<String> a = new LinkedList<>();
		
		a.add("Sumit");
		a.add("Amit");
		a.add("viraj");
		
		 // Displaying the elements of the LinkedList
        System.out.println("LinkedList Elements: " + a);

        // Adding an element to the beginning of the LinkedList
        a.addFirst("Orange");

        // Adding an element to the end of the LinkedList
        a.addLast("Grapes");

        // Displaying the updated elements of the LinkedList
        System.out.println("Updated LinkedList: " + a);

        // Removing the first and last elements from the LinkedList
        a.removeFirst();
        a.removeLast();

        // Displaying the final elements of the LinkedList
        System.out.println("Final LinkedList : " + a);

        // Accessing elements by index
		System.out.println("elemenet at 1st " + a.get(0));

	}

}
