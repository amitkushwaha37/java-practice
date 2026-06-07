package Revision_19122025.loop;

import java.util.concurrent.ConcurrentHashMap;

public class concurrentHashmap {

	public static void main(String[] args) {
		
		ConcurrentHashMap<Integer, String> name= new ConcurrentHashMap<Integer, String>();
		
		name.put(1, "Amit");
		name.put(1, "dARA");
		name.put(2, "Sumit");
		name.put(6, "pankaj");
		name.put(9, "u2");
		System.out.println(name.get(9));
		name.putIfAbsent(3, "ak");
		
		System.out.println(name);

	}

}
