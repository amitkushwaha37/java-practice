package Revision_19122025.loop;

import java.util.HashMap;
import java.util.Map;

public class HashMapNotThreadSafe {

	public static void main(String[] args) throws InterruptedException {

		
		Map<Integer, String> map = new HashMap<>();
		
		
		Thread T1 = new Thread(() -> { 
				for(int i = 0; i< 10000000 ; i++) {
					  // All go to SAME bucket
	                map.put(1, "A");
	                map.put(17, "B");
	                map.put(33, "C");
	                map.put(49, "D");
				}
		});
		
		Thread T2 = new Thread(() -> {
			for (int i = 0; i < 1000000; i++) {
				  map.put(1, "X");
	                map.put(17, "Y");
	                map.put(33, "Z");
	                map.put(49, "W");
			}
			
		});
		
		T1.start();
		T2.start();
		
		T1.join();
		T2.join();
		
		int actualCount = 0;

		for (Map.Entry<Integer, String> entry : map.entrySet()) {
		    actualCount++;
		}

		System.out.println("Size(): " + map.size());
		System.out.println("Actual count: " + actualCount);
			
	}

}
