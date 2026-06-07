package Interview;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Map;

public class occuenceInArray {

	public static void main(String[] args) {
		
		//3.count frequency of Sentence in a Array
		
		String countFre1="java is good Java is bad JAva is awesome is";     
		
		//Max repeated
		Map.Entry<String, Long> occ0 = Arrays.stream(countFre1.split(" ")).map(s->s.toLowerCase()).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
		System.out.println(occ0);  // with count
		System.out.println(occ0.getKey()); // withoutCount 
		
		System.out.println();
		
		// first repeated 
		//first repeating only
		Map.Entry<String,Long> occ1=Arrays.stream(countFre1.split(" ")).map(s->s.toLowerCase()).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(s-> s.getValue() >1).findFirst().orElse(null);
        System.out.println(occ1);
		
        System.out.println();
		
		Map<String,Long> occ=Arrays.stream(countFre1.split(" ")).map(s->s.toLowerCase()).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(s-> s.getValue() >1).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue ));
	        System.out.println(occ);
		//print only key
		occ.forEach((w,k) -> System.out.println(w));
		
		
		System.out.println("==================================================");
		
		String[] arr = {"java", "is", "good", "Java", "is", "bad", "JAva", "is", "awesome", "is"};
		
		Map.Entry<String,Long> occ11 =Arrays.stream(arr).map(String::toLowerCase).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
		System.out.println(occ11);
		
		List<String> er=Arrays.asList("java", "is", "good", "Java", "is", "bad", "JAva", "is", "awesome", "is");
		
	Map.Entry<String, Long> rd=	er.stream().map(String::toLowerCase).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
System.out.println(rd);


int [] arru ={3,4,5,6,7,3,4,5,6,0,7,8};

Map<Integer,Long> occ2     =Arrays.stream(arru).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

System.out.println(occ2);

	}
}
