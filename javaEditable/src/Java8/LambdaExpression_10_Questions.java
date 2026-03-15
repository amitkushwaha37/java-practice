package Java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class LambdaExpression_10_Questions {
			public static void main(String[] args) {
		
//		List<String> list = new ArrayList<String>(Arrays.asList("java", "lambda", "stream", "function", "expression"));
//		//For integer too
//		List<Integer> list2 = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5));

		//stream API with lambda expression 
		
//		1. Sort a List of Strings
//		list.stream().sorted().forEach(System.out::println);
//		System.out.println("--------------------------");
//		list.stream().sorted((a,b) -> b.compareTo(a)).forEach(System.out::println);
//	
		
//		2. Filter Words Starting with a Vowel
//        List<String> words = Arrays.asList("apple", "banana", "orange", "grape", "elephant", "umbrella", "cat");
//		List<String> filterWords = words.stream().filter(n -> "aeiou".contains(String.valueOf(Character.toLowerCase(n.charAt(0))))).collect(Collectors.toList());
//		System.out.println(filterWords);
		
//		3. Find All Even and Odd Numbers
//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//        List<Integer> filterNumbers = numbers.stream().filter(n -> n % 2 == 0 ).collect(Collectors.toList());
//        List<Integer> filterNumbers2 = numbers.stream().filter(n -> n % 2 != 0 ).collect(Collectors.toList());
//
//        System.out.println(filterNumbers);
//        System.out.println(filterNumbers2);
		
//		4. Convert a List of Strings to Uppercase
//        List<String> words = Arrays.asList("java", "lambda", "stream");
//        List<String> upperCase = words.stream().map(String::toUpperCase).collect(Collectors.toList());
//        System.out.println(upperCase);
		
//		5. Find the Maximum and Minimum Number
//        List<Integer> numbers = Arrays.asList(4, 7, 1, 9, 12, 3, 5);
//        System.out.println(numbers.stream().max(Integer::compare).get());
//        System.out.println(numbers.stream().min(Integer::compare).get());
	
//		6. Count Strings of a Given Length (>5 characters)
//        List<String> words = Arrays.asList("hello", "world", "java", "lambda", "expression");
//        System.out.println(words.stream().filter((n) -> n.length()>5).count());
	
		
		
//		1. Using Lambda with Arrays (Sorting an Array)
//        String[] words = {"apple", "banana", "grape", "cherry"};
//        Arrays.sort(words, (a, b) -> b.compareTo(a));
//        System.out.println(Arrays.toString(words));
        		
		
	}
}
