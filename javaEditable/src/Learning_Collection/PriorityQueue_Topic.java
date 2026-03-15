package Learning_Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.PriorityQueue;

public class PriorityQueue_Topic {
	public static void main(String[] args) {
		
//		1. Write a Java program to create a priority queue, add some colors (strings) and print out the elements of the priority queue.
		PriorityQueue<String> priorityQueue = new PriorityQueue<String>(Arrays.asList("Sumit", "Amit", "Vinod", "Raj"));
//		System.out.println(priorityQueue);
		
//		2. Write a Java program to iterate through all elements in the priority queue.
//		for(String string : priorityQueue) {
//			System.out.println(string);
//		}
		
//		3. Write a Java program to add all the elements of a priority queue to another priority queue.
//		PriorityQueue<String> priorityQueue2 = new PriorityQueue<String>(priorityQueue);
//		priorityQueue2.add("Ram");
//		priorityQueue2.add("Sham");
//		System.out.println(priorityQueue2);
		
//		4. Write a Java program to insert a given element into a priority queue.
//		priorityQueue.offer("Viraj");
//		System.out.println(priorityQueue);
		
//		5. Write a Java program to remove all elements from a priority queue.
//		priorityQueue.clear();
//		System.out.println(priorityQueue);
		
//		6. Write a Java program to count the number of elements in a priority queue.
//		System.out.println(priorityQueue.size());
		
//		7. Write a Java program to compare two priority queues.
//		PriorityQueue<String> priorityQueue3 = new PriorityQueue<String>(Arrays.asList("Sumit", "Amit", "Vinod", "Raj"));
//		for(String string : priorityQueue) {
//			System.out.println(priorityQueue3.contains(string) ? "Yes" : "No");
//		}

//		8. Write a Java program to retrieve the first element of the priority queue.
//		System.out.println(priorityQueue.peek());
		
//		9. Write a Java program to retrieve and remove the first element.
//		System.out.println(priorityQueue.poll());
//		System.out.println(priorityQueue);
		
//		10. Write a Java program to convert a priority queue to an array containing all its elements.
//		ArrayList<String> arrayList = new ArrayList<String>(priorityQueue);
//		System.out.println(arrayList);
		
		//Its just an reverse example using ListIterator which only can use with arrayList
//		ListIterator<String> reverIterator = arrayList.listIterator(arrayList.size());
//		while(reverIterator.hasPrevious()) {
//			System.out.println(reverIterator.previous());
//		}
		
//		11. Write a Java program to convert a Priority Queue element to string representations.
//		System.out.println(priorityQueue.toString()); //static string, immutable, Cannot add/remove elements, No sorting, just a string

		
//		12. Write a Java program to change priorityQueue to maximum priority queue.
//		PriorityQueue<Integer> priorityQueue2 = new PriorityQueue<Integer>(Collections.reverseOrder());
//		priorityQueue2.addAll(Arrays.asList(89, 82, 70, 25, 16, 22, 36, 10, 14));
//		while(!priorityQueue2.isEmpty()) {
//			System.out.print (priorityQueue2.poll() + " ");
//		}
	}
}
