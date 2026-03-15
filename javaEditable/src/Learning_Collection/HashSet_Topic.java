package Learning_Collection;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class HashSet_Topic {
	public static void main(String[] args) {
		
//		1. Write a Java program to append the specified element to the end of a hash set.
		HashSet<String> hashSet = new HashSet<String>(Arrays.asList("Sumit", "Amit", "Vinod", "Raj"));
//		System.out.println(hashSet);
		
//		2. Write a Java program to iterate through all elements in a hash list.
//		Iterator<String> iterator = hashSet.iterator();
//		while(iterator.hasNext()) {
//			System.out.println(iterator.next());
//		}
		
//		3. Write a Java program to get the number of elements in a hash set.
//		int num = hashSet.size();
//		System.out.println(num);
		
//		4. Write a Java program to empty an hash set.
//		hashSet.clear();
//		System.out.println(hashSet);
		
//		5. Write a Java program to test if a hash set is empty or not.
//		boolean b = hashSet.isEmpty();
//		System.out.println(b);
		
//		6. Write a Java program to clone a hash set to another hash set.
//		HashSet<String> hashSet2 = new HashSet<String>();
//		hashSet2 = (HashSet<String>)hashSet.clone();
//		System.out.println(hashSet2);
		
//		7. Write a Java program to convert a hash set to an array.
//		String [] arr = new String[hashSet.size()];
//		hashSet.toArray(arr);
//		for(int i = 0; i < arr.length; i++) {
//			System.out.println(arr[i]);
//		}

//		8. Write a Java program to convert a hash set to a tree set.
//		Set<String> treeSet = new TreeSet<String>(hashSet);
//		for(String string : treeSet) {
//			System.out.println(string);
//		}
//		
//		9. Write a Java program to find numbers less than 7 in a tree set.
//        TreeSet<Integer> numbers = new TreeSet<>(Arrays.asList(1, 3, 5, 7, 9, 2, 4, 6, 8, 10));
//        numbers.stream().filter(n-> n < 7).forEach(System.out::println); //using stream api 
//        SortedSet<Integer> lessThanSeven = numbers.headSet(7); // using SortedSet interface
//        for (Integer integer : lessThanSeven) {
//			System.out.println(integer);
//		}
//        
//		10. Write a Java program to compare two hash set.  // Set removes the dublicates that is why it will only show two output for this 
//		HashSet<String> hashSet2 = new HashSet<String>(Arrays.asList("Ram", "Amit", "Sham", "Raj"));
//         for (String element : hashSet){
//             System.out.println((hashSet2.contains(element) ? "Yes" : "No"));
//          }      

//		11. Write a Java program to compare two sets and retain elements that are the same.
//		HashSet<String> hashSet2 = new HashSet<String>(Arrays.asList("Ram", "Amit", "Sham", "Raj"));
//		hashSet.retainAll(hashSet2);
//		System.out.println(hashSet);
		
//		12. Write a Java program to remove all elements from a hash set.
//		hashSet.clear();
//		System.out.println(hashSet);




	}
}
