package Interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DuplicateNumberArray_List {

	public static void main(String[] args) {
		
		List<Integer> numDup = Arrays.asList(2,3,4,5,6,3,2,5,6,7);
		
		Map<Integer,Long> j=numDup.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(s -> s.getValue()>1).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
		System.out.println(j);
		j.forEach((d,f) -> System.out.println(d));
		
		String [] s = {"8","9","4","7","8","7","7"};
		
		 List<Integer> nums = Arrays.asList(11,23,34,45,56,67,34,23,34,45,97);
	     List<Integer> nums1 = Arrays.asList(11,23,34,45,56,67,34,23,34,45,99,66,44);
	     //
	     List<Integer> numsConcat=Stream.concat(nums.stream(), nums1.stream()).distinct().collect(Collectors.toList());
		
		System.out.println(numsConcat);
		
	int f=	numsConcat.stream().mapToInt(l -> l).max().orElse(0);
	System.out.println(f);
		
		List<Integer>  commonNums=nums.stream().filter(n -> !nums1.contains(n)).distinct().collect(Collectors.toList());
	
		System.out.println(commonNums);
		
		Set<Integer> dup = new LinkedHashSet<>();
		
		List<Integer> km=Stream.concat(nums.stream(), nums1.stream()).filter(nq -> !dup.add(nq)).distinct().collect(Collectors.toList());
		
		System.out.println(km);
		
		//Find Maximum Element
		
		Integer maxNumb=Stream.concat(nums.stream(), nums1.stream()).distinct().max((a,b) ->a.compareTo(b)).orElse(null);
		
		System.out.println(maxNumb);
		
		//find 2nd highest
		
	Integer k=	Stream.concat(nums.stream(), nums1.stream()).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);
	
	System.out.println(k);
	}

}
