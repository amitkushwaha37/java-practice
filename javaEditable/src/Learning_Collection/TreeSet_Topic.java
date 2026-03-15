package Learning_Collection;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.TreeSet;

import iterator.iterator;

public class TreeSet_Topic {
	public static void main(String[] args) {
	
		
		
//		1. Write a Java program to create a tree set, add some colors (strings) and print out the tree set.
		TreeSet<String> treeSet = new TreeSet<String>(Arrays.asList("Sumit", "Amit", "Vinod", "Raj"));
//		System.out.println(treeSet);
		
//		2. Write a Java program to iterate through all elements in a tree set.
//		for(Object obj: treeSet) {
//			System.out.println(obj);
//		}
		
//		3. Write a Java program to add all the elements of a specified tree set to another tree set.
//		TreeSet<String> treeSet2 = new TreeSet<String>(Arrays.asList("Tiger", "Lion", "Bear", "Sheep"));
//		treeSet2.addAll(treeSet);
//		System.out.println(treeSet2);
		
//		4. Write a Java program to create a reverse order view of the elements contained in a given tree set.
//		Iterator<String> reverse = treeSet.descendingIterator();
//		while(reverse.hasNext()) {
//			System.out.println(reverse.next());
//		}

//		5. Write a Java program to get the first and last elements in a tree set.
//		System.out.println(treeSet.first());
//		System.out.println(treeSet.last());

//		6. Write a Java program to clone a tree set list to another tree set.
//		TreeSet<String> clone = (TreeSet<String>) treeSet.clone();
//		System.out.println(clone);
		
//		7. Write a Java program to get the number of elements in a tree set.
//		System.out.println(treeSet.size());
		
//		8. Write a Java program to compare two tree sets.
//		TreeSet<String> treeSet3 = new TreeSet<String>(Arrays.asList("Sumit", "Pencil", "Eraser", "Sharpener"));
//		for(String string: treeSet) {
//			System.out.println((treeSet3.contains(string)? "Yes" : "No"));
//		}

//		9. Write a Java program to find numbers less than 7 in a tree set.
		TreeSet<Integer> treeSet4 = new TreeSet<Integer>(Arrays.asList(4, 5, 2, 6, 1, 8, 7, 9, 3));
//		System.out.println(treeSet4.headSet(7));
		
//		10. Write a Java program to get the element in a tree set which is greater than or equal to the given element.
//		System.out.println(treeSet4.ceiling(0));
		
//		11. Write a Java program to get the element in a tree set less than or equal to the given element.
//		System.out.println(treeSet4.floor(10));
		
//		12. Write a Java program to get the element in a tree set strictly greater than or equal to the given element.
//		System.out.println(treeSet4.higher(1));
		
//		13. Write a Java program to get an element in a tree set that has a lower value than the given element.
//		System.out.println(treeSet4.lower(2));
		
//		14. Write a Java program to retrieve and remove the first element of a tree set.
//		System.out.println(treeSet.pollFirst());
		
//		15. Write a Java program to retrieve and remove the last element of a tree set.
//		System.out.println(treeSet.pollLast());
		
//		16. Write a Java program to remove a given element from a tree set.
//		treeSet.remove("Sumit");
//		System.out.println(treeSet);
		
	}
}
