package Collection_Programming;

import java.util.HashMap;

public class P04_HashMap {

	public static void main(String[] args) {
		
		HashMap<Integer,String> h = new HashMap<>();
		h.put(1, "amit");
		h.put(2, "Sumit");
		
		boolean b=h.containsKey(1);
		System.out.println(b);
		
		boolean b1 = h.containsValue("amit");
		System.out.println(b1);
		
		h.remove(2,"Sumit");
		System.out.println(h);
		
		if(h.containsKey(1)) {
			System.out.println(h.get(1));
		}
 	
	}

}
