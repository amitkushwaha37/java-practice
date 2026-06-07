package Revision_19122025.loop;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class NonRepeatingCharMap {

	public static void main(String[] args) {

      String s= "amitKKAMI";
      
      s=s.toLowerCase();
      
      char[]c = s.toCharArray();
      
      HashMap<Character, Integer> nonrep = new HashMap<>();
      
      for(int i=0; i<c.length; i++) {
    	  
    	  char ch = c[i];
    	  
    	  if(nonrep.containsKey(ch)) {
    		  int count = nonrep.get(ch) +1;
    		  nonrep.put(ch, count);
    		  
    	  }else {
    		  nonrep.put(ch, 1);
    	  }
      }
		System.out.println(nonrep);
		
		for (int i = 0; i < c.length; i++) {
			char ch = c[i];
			if(nonrep.get(ch)==1) {
				
				System.out.println(ch);
				break;
			}
		}
		
		System.out.println("using Stream");
		
		
		HashMap.Entry<Character,Long> cd = s.chars().mapToObj(cu -> (char)cu).map(Character::toLowerCase).collect(Collectors.groupingBy(b->b,LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(n-> n.getValue()==1).findFirst().orElse(null);
      if(cd != null) {
		System.out.println(cd.getKey());
      }
      else {
    	  System.out.println("No unique character found");
      }

	}

}
