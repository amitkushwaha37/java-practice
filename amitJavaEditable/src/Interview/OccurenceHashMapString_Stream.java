package Interview;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccurenceHashMapString_Stream {

	public static void main(String[] args) {

		String occ = "trivananthapuram";
		// String occ = "123454367823";

		// using Stream

		Map<Character, Long> entry0 = occ.chars().mapToObj(s -> (char) s)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().filter(s -> s.getValue() < 2)
				.collect(Collectors.toMap(Map.Entry::getKey, s -> s.getValue()));

		System.out.println(entry0);

		Map.Entry<Character, Long> entry1 = occ.chars().mapToObj(s -> (char) s)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().filter(s -> s.getValue() == 1).skip(1).findFirst().orElse(null);

		System.out.println(entry1);
	
		System.out.println(entry1.getKey());

		Character entry = occ.chars().mapToObj(s -> (char) s)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().filter(s -> s.getValue() == 1).map(s -> s.getKey()).skip(1).findFirst()
				.orElse(null);

		System.out.println(entry);
		System.out.println("==================");

		Map<String, Long> ijs = Arrays.stream(occ.split(""))
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

		System.out.println(ijs);

		Map.Entry<String, Long> ij = Arrays.stream(occ.split(""))
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().filter(s -> s.getValue() == 1).skip(1).findFirst().orElse(null);

		System.out.println(ij);
		
		System.out.println("==============max=========");
		//find max count (using sort)
		
		Map.Entry<Character,Long> mab=occ.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())).entrySet().stream().sorted(Map.Entry.<Character,Long>comparingByValue().reversed()).findFirst().orElse(null);
		System.out.println(mab);
		////find max count (using max)
		
		Map.Entry<Character, Long> mav= occ.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
			System.out.println(mav);
			
			//using array in max
			
		Map.Entry<String, Long> lk	=Arrays.stream(occ.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
		System.out.println(lk);
		
		System.out.println("=====================");

		// using hashmap
		// char[] ch = occ.toCharArray();

		HashMap<Character, Integer> map = new LinkedHashMap<>();
		// ch
		for (char c : occ.toCharArray()) {

			map.put(c, map.getOrDefault(c, 0) + 1);

//			if(map.containsKey(c)) {
//				int count = map.get(c) + 1;
//				map.put(c, count);
//			}else {
//				map.put(c, 1);
//			}
		}
		System.out.println(map);

		for (Map.Entry<Character, Integer> oc : map.entrySet()) {
			if (oc.getValue() == 1) {
				System.out.println(oc.getKey());
				break;
			}
		}
		
		
	//only distinct using raw logic
		
		  double [] num = {5,4,6,7,8,1,1,8.3,9.4};
	       
	       boolean [] b = new boolean[num.length];
	       
	       for(int i = 0; i< num.length; i++){
	           if(b[i] ==false){
	               int count =1;
	               
	               for(int j = i+1; j <num.length; j++){
	                   if(num[i] == num[j]){
	                       count++;
	                       b[j]=true;
	                   }
	               }
	               if(num[i]==(int) num[i]){
	                     System.out.println((int)num[i]);
	               }else{System.out.println(num[i]);
	              
	               }
	           }
	       }
	       
	       
	       
	       
	       //using HashMap distinct
	       
	       double [] num1 = {5,4,6,7,8,1,1,8.3,9.4};
	       
	       HashMap<Double,Integer> map1 = new LinkedHashMap<>();
	       
	     for(double c: num1){
	         map1.put(c, map1.getOrDefault(c, 0) + 1);
	     }
	     
	    for(Map.Entry<Double,Integer> entry11: map1.entrySet()){
	        
	        double key = entry11.getKey();
	        
	        if(key==(int) key){
	        System.out.println((int) key);
	        }
	        else{
	            System.out.println(key);
	        }
	    }
		
		
		
		

	}

}
