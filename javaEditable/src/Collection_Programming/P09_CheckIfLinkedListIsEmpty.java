package Collection_Programming;

import java.util.LinkedList;

public class P09_CheckIfLinkedListIsEmpty {

	public static void main(String[] args) {
		LinkedList<String> a = new LinkedList<>();
		
		a.add("Sumit");
		a.add("Amit");
		a.add("viraj");
		
		//checking if linkedList is empty with using isEmpty();
		System.out.println(a.isEmpty());
		
		//Size of an LinkedList
		System.out.println(a.size());
		
		//checking if linkedList is empty without using isEmpty();
		if(a.size()== 0) {
			System.out.println("LinkedList is Empty");
		}else {
			System.out.println("LinkedList is not Empty");
		}
	}

}
