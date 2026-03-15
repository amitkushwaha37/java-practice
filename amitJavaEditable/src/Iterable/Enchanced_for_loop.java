package Iterable;

import java.util.ArrayList;
import java.util.List;

public class Enchanced_for_loop {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<>();
		list.add("amit");
		list.add("sumit");
		
		System.out.println(list);
		
		for(String name : list) {
			System.out.println(name);
		}
		
	}
	
	
}
