package Java8;

import java.lang.reflect.Array;

//Stream is a functional interface-based API (actually an interface) in Java that 
//provides methods to process sequences of elements in a functional style.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Student{
	int marks;
	
	Student(int marks){
		this.marks=marks;
	}
	
	public int getMarks() {
		return marks;
	}
	
	public static boolean fail(Student s) {
		return s.marks <= 40;
	}
	
	public static int grace(Student s) {
		return s.marks + 5;
	}
	
	
}

class Employee{
	String name;
	List<String> task;
	public Employee(String name, List<String> task) {
		
		this.name = name;
		this.task = task;
	}	
}

class Child implements Comparable<Child>{
	int id;
	String name;
	
	Child(int id, String name) {
		this.id = id;
		this.name = name;
	}
	
	@Override
	public boolean equals(Object o) {
		
		if(this == o) {
			return true;
		}
		if(!(o instanceof Child)) {
			return false;
		}
		
		Child ch = (Child) o;
		return this.id == ch.id && Objects.equals(this.name, ch.name);
	}
	
	@Override
	public int hashCode() {
		
		return Objects.hash(id,name);
		
	}
	
	@Override
	public int compareTo(Child c) {
		return this.id - c.id;
	}
}


//Intermediate → Stream banata hai

//Terminal → Result deta hai

public class Streams {

	public static void main(String[] args) {
	
		System.out.println("========Using filter()==============");
		//Even Number 
		
		List<Integer> even = Arrays.asList(44,333,65,23,765,342);
		
		//by using predicate predefined Functional
		Predicate<Integer> pre = s -> s % 2==0;
		
		for (Integer integer : even) {
			System.out.println(pre.test(integer));
		}
		System.out.println("--------------");
		even.forEach(i -> System.out.println(pre.test(i)));
		System.out.println("=================");
		
		//using stream
		//filter() DOES use a Predicate, Predicate STILL returns true or false
		//filter() returns the true ELEMENT, not the boolean
		
		//You cannot reuse the result  one this use beacuse we not store it
		even.stream().filter(n -> n % 2==0).forEach(System.out::println);
		System.out.println("=========");
		//multiple filter in two ways
		even.stream().filter(n -> n >44).filter(n -> n % 2==0).forEach(System.out::println);
		even.stream().filter(n -> n >44 && n % 2==0).forEach(System.out::println);
		
		//Predicate Stored in Variable
		even.stream().filter(pre).forEach(x -> System.out.println(x));
		
		//. result stored in List ,   You want to reuse the filtered data collect()
		List<Integer> even1	=even.stream().filter(n -> n % 2==0).collect(Collectors.toList());
	
		System.out.println(even1);
		even1.forEach(q->System.out.println(q));
		even1.forEach(System.out::println);
		
		System.out.println("===Now implement Student=====");
		
		List<Student> st= new ArrayList<Student>();
		st.add(new Student(20));
		st.add(new Student(35));
		st.add(new Student(34));
		st.add(new Student(50));
		
	   st.forEach(x-> System.out.println(x.marks));
		
		
		 st.stream().filter(n -> n.marks >= 35).forEach(x -> System.out.println(x.marks));
		
		 System.out.println("========Using map()==============");
		 //map() is used to convert one type of data into another type inside a Stream.
		 //map = transform, not filter, not print
		 //Split words into characters
		 
		 
		 List<Integer> square = Arrays.asList(2,3,4,5,6);
		 
		 Function<Integer, Integer> preSquare = n -> n + n;
		 square.stream().map(preSquare).forEach(System.out::println);
		 
		 System.out.println("-----------------------");
		 square.stream().map(n -> n*n).forEach(System.out::println);
		 System.out.println(".................");
		 square.stream().map(n -> n*n).forEach(n -> System.out.println(n));
		 System.out.println(";;;;;;;;;;;;;;;;;;;");
		 List<Integer> isSquareStore = square.stream().map(n -> n*n).collect(Collectors.toList());
		 System.out.println(isSquareStore);
		 isSquareStore.forEach(n -> System.out.println(n));
		 System.out.println("+++++++++++++==");
		 List<String> name = Arrays.asList("amit", "sumit", "rahul");
		 name.stream().filter(n -> n.length() >4).map(n -> n.length()).forEach(System.out::println);
		 
		 name.stream().map(z -> z.toUpperCase()).forEach(System.out::println);
		 
		 name.stream().map(String::toUpperCase).forEach(System.out::println);
		 
		// Split words into characters
		 
		 name.stream().map(word -> word.split("")).forEach(x -> System.out.println(Arrays.toString(x)));
		 
List<String[]> wspl = name.stream().map(word -> word.split("")).collect(Collectors.toList());	
wspl.forEach(x -> System.out.println(Arrays.toString(x)));
		 System.out.println("<<<<<<<>>>>>>>>>>");
		 
		 List<Student> student = Arrays.asList(new Student(30),new Student(40),new Student(50));
		 //Print only marks (Student → Integer)
		 student.stream().map(stu -> stu.marks).forEach(System.out::println);
		 System.out.println(" mm");
		 
		 //Add 5 grace marks and print
		 student.stream().map(stu -> stu.getMarks() + 5).forEach(System.out::println);
		 System.out.println(" ");
		 
		 //Convert marks to PASS / FAIL
		 student.stream().map( s -> s.getMarks() >= 40 ? "PASS":"FAIL").forEach(System.out::println);
		 System.out.println(" ");
		 
		 //Print marks of PASS student only
		 student.stream().filter(n -> n.getMarks() >= 40).map(n -> n.getMarks()).forEach(System.out::println);
		 System.out.println(" ");
		 
		 //Give 10 bonus marks to passed students only
		 student.stream().filter(n -> n.getMarks() >= 40).map(n -> n.getMarks()+10).forEach(System.out::println);
		 System.out.println(" ");
		 //for use in method reference create n.getMarks() >= 40  this type of logic in Student class and then use ::
		 student.stream().filter(Student::fail).map(Student::getMarks).forEach(System.out::println);

		 System.out.println(" string uppercase ");
		 
		 //Convert marks to String and make UPPERCASE
		 
		List<String> ste= student.stream().map(Student::getMarks) // Integer
		 				 .map(String::valueOf)					  // Integer → String
		 				 .map(String::toUpperCase)    			 // String → String
		 				 .collect(Collectors.toList());
		 System.out.println(ste);
		 
		 System.out.println(" ");
		 List<String> stur = student.stream().map(n -> n.getMarks())
				 							 .map(m -> String.valueOf(m))
				 							 .map(u -> u.toUpperCase())
				 							 .collect(Collectors.toList());
		 stur.forEach(System.out::println);
		 
		 System.out.println("==========flatMap()=========");
		 //flatMap() converts Stream<Stream<T>> into Stream<T>
		 //List ke andar List
//		 flatMap always needs a Stream inside it — that’s why we write u.stream().
//		 Because flatMap() expects a function that returns a Stream, 
//		 and u.stream() converts each inner List into a Stream so it can be flattened.
		 
//		 for (List<Integer> u : num) {
//			    Stream<Integer> s = u.stream();  // THIS LINE
//			    for (Integer x : s) {
//			        System.out.println(x);
//			    }
//			}
		 //=== flatMap(u -> u.stream())

		 
		 List<List<Integer>> num = Arrays.asList(Arrays.asList(1,2),Arrays.asList(3,4),Arrays.asList(5,6),Arrays.asList(7,8));
		 
		 num.stream().flatMap(u->u.stream()).forEach(System.out::println);
		 List<Integer> number=  num.stream().flatMap(u->u.stream()).collect(Collectors.toList());
		 number.forEach(System.out::println);
		 
		 System.out.println("_____Split words into characters____");
		 
		 List<String> words = Arrays.asList("amit", "sumit", "rahul");
		 
		 words.stream()                       // List<String> → Stream<String>
	     .flatMap(word ->               // har word ke liye
	         
	         Arrays.stream(              // array ko stream banaya
	             word.split("")          // word ko letters me tod diya
	         )
	         
	     )
	     .forEach(System.out::println);  // har letter print
		 
		 words.stream().map(x->x.split("")).forEach(x -> System.out.println(Arrays.toString(x)));

		 System.out.println("---Even numbers from multiple lists--");
		 
		 List<List<Integer>> numbersa = Arrays.asList(Arrays.asList(10,15,20),Arrays.asList(25,30),Arrays.asList(35,40));
		 
		 List<Integer> evenNumber=numbersa.stream().flatMap(x -> x.stream()).filter(x -> x % 2==0).collect(Collectors.toList());
		 evenNumber.forEach(System.out::println);
		 
		 System.out.println("---Square of all numbers--");
		 
		numbersa.stream().flatMap(list -> list.stream()).map(x -> x * x).forEach(x->System.out.println(x));
	
	//Employee -> List of task
		
		List<Employee> emp = Arrays.asList(new Employee("amit", Arrays.asList("sre","sde")),
										   new Employee("sumit", Arrays.asList("acc","rbac")),
										   new Employee("OLP", Arrays.asList("rbac","sre")));
		//All task (unique)
		emp.stream().flatMap(list -> list.task.stream()).distinct().forEach(System.out::println);
		
		System.out.println("==============");
		
		List<List<String>> data = Arrays.asList(
			    Arrays.asList("A", "B"),
			    Arrays.asList("C", "D")
			);

		data.stream().flatMap(x -> x.stream()).forEach(System.out::print);
		System.out.println();
	//	Find total count of all numbers
		
		List<List<Integer>> list = Arrays.asList(
			    Arrays.asList(1,2,3),
			    Arrays.asList(4,5)
			);

	long count =list.stream().flatMap(x->x.stream()).count();
	System.out.println(count);
	
	System.out.println("==========distinct()===========");
	
	List<Integer> li = Arrays.asList(1,2,2,3,1,3);
	
	li.stream().distinct().forEach(System.out::println);
	
	List<Child> ci = Arrays.asList(new Child(2, "amit"), new Child(2, "amit"), new Child(3, "ak"));
	// 1. hashCode() check
	// 2. same bucket mila?
	// 3. equals() call
	// 4. agar equals true → duplicate → remove
	//distinct() works only if equals() and hashCode() are properly overridden 
	//Primitive / Wrapper case (no issue)
	ci.stream().distinct().forEach(x -> System.out.println(x.id + "==" + x.name));
	
	/*
	 * IMPORTANT NOTE:
	 * -------------------------------------------------------------
	 * distinct() works only if equals() and hashCode() are
	 * properly overridden for custom objects.
	 *
	 * Reason:
	 * distinct() internally uses hashCode() first
	 * and then equals() to identify duplicate elements.
	 *
	 * If equals() and hashCode() are NOT overridden,
	 * distinct() treats objects with same data
	 * as different (because references are different).
	 *
	 * -------------------------------------------------------------
	 * Primitive / Wrapper Case:
	 * -------------------------------------------------------------
	 * No issue with primitives or wrapper classes (Integer, String, etc.)
	 * because they already provide proper implementations
	 * of equals() and hashCode().
	 */

	
	
	Child cu = new Child(4, "q");
	Child cuq = new Child(4, "q");
	
	System.out.println(cu.equals(cuq));
	System.out.println(cu==cuq);
	
	System.out.println("==========sorted()============");
	
	List<Integer> so = Arrays.asList(8,3,5,8,9,1,2,6);
	
	Collections.sort(so);
	System.out.println(so);
	
	List<Integer>  sort=so.stream().distinct().sorted().filter(n -> n >= 3).map(n -> n + n).collect(Collectors.toList());

	sort.forEach(System.out::println);
	
  so.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
  
  System.out.println();
  so.stream().sorted((a,b) -> a-b).forEach(System.out::println);  //ascending
  so.stream().sorted((a,b) -> b-a).forEach(System.out::println);  //descending
  
  List<Child> sor = Arrays.asList(new Child(3, "Amit"),
	        new Child(1, "Rahul"),
	        new Child(2, "Neha"));
	
  System.out.println("old way");
 List<Child> cn =sor.stream().sorted((s,s1) -> s.id-s1.id).collect(Collectors.toList());
 cn.forEach(s->System.out.println(s.id + "=" + s.name ));
 
 System.out.println();
 //Comparator.comparing() is needed because Java does NOT know how to compare your custom objects unless you explicitly tell it.
 System.out.println("New way");
 List<Child> cns = sor.stream().sorted(Comparator.comparing(s-> s.name)).collect(Collectors.toList());
 cns.forEach(s->System.out.println(s.id + "=" + s.name ));
 
 
 System.out.println("====comparable=====");
 //When you DON’T need Comparator.comparing 
 //If your class implements Comparable:      public int compareTo(Child o)
 //Then you can simply write: stream().sorted()

 List<Child> cl = sor.stream().sorted().collect(Collectors.toList());  
 cl.forEach(x -> System.out.println(x.id + " = "+ x.name));
	
System.out.println();

	List<String> worids = Arrays.asList("Java", "SpringBoot", "API");

	List<String> wodly=worids.stream().sorted((a,b) -> b.length() - a.length()).collect(Collectors.toList());
	
	System.out.println(wodly);
	wodly.forEach(System.out::println);
	wodly.forEach(x->System.out.println(x));
	for (int i = 0; i < wodly.size(); i++) {
		System.out.println(wodly.get(i));
	}
	for(String a: wodly) {
		System.out.println(a);
	}
	
	System.out.println();
	System.out.println("------------limit()-------");
	//// limit(n) means:  Give me ONLY the first n elements from the stream
	System.out.println();
	
	//Example 1: limit() with List
	
	List<Integer> listL = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5));
	
	List<Integer> lLt = listL.stream().limit(3).collect(Collectors.toList());  //// take first 3 elements
	System.out.println(lLt);
	for (Integer integer : lLt) {
		System.out.println(integer);
	}
	
	System.out.println();
	//limit() with Array
	
	int[] lm = {1,2,3,4,5,6};
	
	int[] lmq = Arrays.stream(lm).limit(2).toArray();  //// convert IntStream → int[]
	
	System.out.println(Arrays.toString(lmq));
	for (int i : lmq) {
		System.out.println(i);
	}
	System.out.println();
	//If you want the sum of first 2 elements
	int lmw = Arrays.stream(lm).limit(2).sum();  // terminal operation sum()
	System.out.println(lmw);
	
	System.out.println();
	
	Arrays.stream(lm).limit(2).forEach(System.out::println);
	
	//If you want a List<Integer>
	//// int → Integer boxed
	List<Integer> lse = Arrays.stream(lm).boxed().limit(2).collect(Collectors.toList());
	System.out.println(lse);
	
	//Double the first 2 numbers, then sum
	   
	int resq = Arrays.stream(lm).limit(2).map(x -> x * 2).sum();
	System.out.println(resq);
	
	System.out.println("==double boxed and int===");
	//int[] lm = {1,2,3,4,5,6};
	// int to integer = boxed
	//Way 1: map() + collect() → List → sum
	List<Integer> lit = Arrays.stream(lm).limit(2).boxed().collect(Collectors.toList());
	int sum = lit.stream()
			// .mapToInt(x -> x.intValue())
			.mapToInt(Integer::intValue)
			.sum();
	System.out.println(sum);
	
	
	System.out.println();
	
	//Convert to String length (mapToInt example)
	
	String[] arr = {"Java", "Stream", "API"};

	int leng = Arrays.stream(arr).limit(2).mapToInt(x -> x.length()).sum(); // add first two number beacause limit is 2
	System.out.println(leng);
	
	System.out.println();
	System.out.println("===limit() with Set=====");
	
	Set<String> set = new HashSet<>();
	set.add("A");
	set.add("B");
	set.add("C");
	set.add("D");
	set.add("E");
	
	Set<String> se = set.stream().limit(2).collect(Collectors.toSet());
	se.forEach(System.out::println);
	
	System.out.println();
	System.out.println("==1st 3 even number=====");
	List<Integer> ev1 = Arrays.asList(1,2,3,4,5,6,7,8,9);
	
	ev1.stream().filter(x -> x % 2==0).limit(3).forEach(System.out::println);
	System.out.println();
	ev1.stream()
	. sorted((a,b) -> b-a)
	//.sorted(Comparator.reverseOrder())
	.limit(3).forEach(System.out::println);
	
	long count1 =Stream.iterate(2, n -> n*2).limit(10).count();
	System.out.println(count1);
	
	Stream.iterate(1, n -> n + 1)   //infinite
	.limit(5)
    .forEach(System.out::println);
	
	System.out.println();
	String s = "PROGRAMMING";
	System.out.println("====IT ASCII====");
	//IT PRINT ASCII VALUE
	s.chars().limit(4).forEach(x->System.out.println(x));
	System.out.println();
	s.chars().limit(4).forEach(x->System.out.print((char)x));
	System.out.println();
	//another way
	s.chars()
	 .mapToObj(c -> (char) c)
	 .limit(4)
	 .forEach(System.out::print);
System.out.println();
	System.out.println("====hashmap===========");
	
	HashMap<Integer,String> hs= new HashMap<>();
	hs.put(1, "amit");
	hs.put(4, "suresh");
	hs.put(2, "sumit");
	hs.put(3, "pankaj");
	hs.put(5, "ramesh");
	
	hs.entrySet().stream().limit(3).forEach(e -> System.out.println(e.getKey() + " = "+ e.getValue() + (" length=" + e.getValue().length())));
	
	//filter by key and value
	
	hs.entrySet().stream().filter(x -> x.getKey() > 2 && x.getValue().startsWith("s")).forEach(x-> System.out.println(x.getKey()+ " = "+ x.getValue()));
	
	//entrySet() WITH map() (Transforming Data)
	//Convert Map → List of values
	System.out.println();
	List<String> names= hs.entrySet().stream().map(x -> x.getValue()).collect(Collectors.toList());
	names.forEach(System.out::println);
	
	System.out.println();
	//entrySet() WITH sorted()
	
Map<Integer,String> mp=	hs.entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors.toMap(e->e.getKey() , e ->e.getValue()));
	//forEach(x -> System.out.println(x.getKey()+ " = "+ x.getValue()));
 mp.forEach((k,v) -> System.out.println(k +" = " + v));
	
 for (Map.Entry<Integer, String> entry : mp.entrySet()) {
	System.out.println(entry.getKey() + " = " + entry.getValue());
	
}
 
	System.out.println();
	
	
	//Top 2 largest values
	// in hasmap ordernot mantain
	
//	Value String desc	(a,b) -> b.getValue().compareTo(a.getValue())
//	Key Integer desc	(a,b) -> b.getKey() - a.getKey()
//	Entry directly	❌ Not possible
//	Integer stream	(a,b) -> b - a
	
	
	//below 3 sorted will sorted() will work
	//Map<Integer,String> mps=hs.entrySet().stream().sorted(Map.Entry.<Integer,String>comparingByValue().reversed()).limit(2).collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue()));
	Map<Integer,String> mps=hs.entrySet().stream().sorted((a,b) -> b.getValue().compareTo(a.getValue())).limit(2).collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue()));
	mps.forEach((x,y) -> System.out.println(x + " = "+ y));
	System.out.println();
	// for maintaining order
	Map<Integer,String> mis = hs.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).limit(2).collect(Collectors.toMap(x -> x.getKey(), x -> x.getValue(),(a,b)-> b,LinkedHashMap::new));
	mis.forEach((x,y) -> System.out.println(x + " = " + y));
		
	
//	HashMap<Integer,String> hs= new HashMap<>();
//	hs.put(1, "amit");
//	hs.put(4, "suresh");
//	hs.put(2, "sumit");
//	hs.put(3, "pankaj");
//	hs.put(5, "ramesh");
//	
	System.out.println();
	//Write a Java 8 Stream program to find the Map entry having the maximum value from a Map<Integer, String> and print its key and value.
	
//	| Type        | Meaning                  |
//	| ----------- | ------------------------ |
//	| `Map`       | Multiple key-value pairs |
//	| `Map.Entry` | Single key-value pair    |

	
	
Map.Entry<Integer, String> hq=    hs.entrySet().stream().max(Map.Entry.comparingByValue()).get();
     System.out.println(hq.getKey() + " = "+ hq.getValue());
	System.out.println();
	
//	Stream me hota hai | Optional me hota hai
//	filter()	       | get()
//	map()	           | orElse()
//	collect()	       | ifPresent()
//					   | findFirst()
//					   | orElseThrow()
//	sorted()	       | ❌ collect nahi
	
	//1. way -> convert to stream below jaisa   max-> Optional return karta hai   Optional → Stream convert karo:
Map<Integer,String> hw= hs.entrySet().stream().max(Map.Entry.comparingByValue()).stream().collect(Collectors.toMap(x-> x.getKey(), x->x.getValue()));   
System.out.println(hw);           
hw.forEach((x,y) -> System.out.println(x + "=" + y ));
	
	// 2. way -> max ke baad optional use karo
           
   Map.Entry<Integer, String> jq = hs.entrySet().stream().max(Map.Entry.comparingByValue()).get();      
             System.out.println(jq);
             System.out.println(jq.getKey() + " = "+ jq.getValue());
//             Map → Many entries → forEach ✔
//             Entry → Single pair → forEach ❌ // Map.Entry  max hai to single entry rahega to foreach not allowed
  //           jq.forEach((x,y) -> System.out.println(x + "=" + y ));
             
             
             System.out.println("+=======SKIP()======+");
//             skip() is an intermediate operation in Java Stream API.
//
//             👉 It skips (ignores) the first N elements of a stream and processes the rest.
             
             //Second Highest
             
             List<Integer> sc= Arrays.asList(3,5,6,7,8);
             
             sc.stream().sorted(Comparator.reverseOrder()).skip(1).limit(1).forEach(System.out::println);
     List<Integer> am=        sc.stream().sorted(Comparator.reverseOrder()).skip(1).limit(1).collect(Collectors.toList());
             System.out.println(am);
             
          Integer ak = sc.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();   
             System.out.println(ak);
             
             System.out.println();
             //===================================================
             
             System.out.println("=================reduce()==================================");
//             reduce() ek terminal operation hai Stream API me.
//             Iska use hota hai collection ke saare elements ko combine karke single result banane ke liye.
//
//             👉 Simple words me: “List ko ek value me reduce kar do”
//             Jaise: sum, product, max, min, string join, etc.
           System.out.println();
           
           //Sum of Numbers
           
           List<Integer> ns= Arrays.asList(2,5,6,7,8);
           //without using reduce
           int sum1 = ns.stream().mapToInt(n -> n).sum();
           System.out.println(sum1);
           
           //using REDUCE
           
           int sum2= ns.stream().reduce(0,(a,b) -> a+ b);
           // 0 = identity
           // a = previous result
           // b = current element
           System.out.println(sum2);
             
             
             int mul=ns.stream().reduce(1, (a,b) -> a * b);
             System.out.println(mul);
             
             // List<Integer> ns= Arrays.asList(2,5,6,7,8);
             //another way to find max
             //1.way
             int max=ns.stream().reduce(Integer.MIN_VALUE,(a,b)-> a>b?a:b);
             System.out.println(max);
             
             //2.way
             int max1 = ns.stream().reduce((a,b) ->Integer.max(a, b)).get();
             System.out.println(max1);
             
             //3.way
             int max2 = ns.stream().reduce(Integer::max).get();
             System.out.println(max2);
             
             List<String> jo = Arrays.asList("Amit","Sumit","vinod","Sunny","Aks");
             
            String wo=jo.stream().reduce("",(a,b) -> a + " "+ b).trim();
             System.out.println(wo);
             
             String wor = jo.stream().collect(Collectors.joining(","));
             System.out.println(wor);
             
            // int marks;
         	
         //	Student(int marks){
//         		this.marks=marks;
//         	}
             
             List<Student> cn1 = Arrays.asList(new Student(1000),new Student(2000), new Student(3000));
             
             int a=cn1.stream().map(e -> e.marks).reduce(0,(y,b) -> Integer.sum(y, b));
             int aa=cn1.stream().map(e -> e.marks).reduce(0,(y,b) -> y+b);
            int aaa = cn1.stream().map(e-> e.marks).reduce(0,Integer::sum);
             System.out.println(a);         
             System.out.println(aa);
             System.out.println(aaa);
             
             
             System.out.println("====groupingBy()=====");
             //groupingBy() = “Put similar items into same bucket”
             //Group names by first letter
             
             //List<String> jo = Arrays.asList("Amit","Sumit","vinod");
             Map<Character, List<String>>  nji =jo.stream().collect(Collectors.groupingBy(namea -> namea.charAt(0)));
            System.out.println(nji);
            
            //Names ko unki length ke basis pe group karna.
            
            List<String> names1 =
                    Arrays.asList("amit","ankit","ravi","raj","sam");
            
            Map<Integer,List<String>> namesL = names1.stream().collect(Collectors.groupingBy(sl-> sl.length() ));
            System.out.println(namesL);
            
            //Numbers ko even / odd me group karna.
            
            List<Integer> listr =
                    Arrays.asList(10,15,20,25,30);
            
            Map<String,List<Integer>> eo=listr.stream().collect(Collectors.groupingBy(ex->ex % 2==0 ?"even" : "odd"));
       System.out.println(eo);
       
       
       //Group by First Letter (Uppercase) only 1 letter (note:- pura uppercase ke liye map stream use kr sakte ho but for first letter uppercase niche wala deko)
       
       Map<Character,List<String>> upc=names1.stream().collect(Collectors.groupingBy(namesw->namesw.toUpperCase().charAt(0)));
       System.out.println(upc);
    
       
       //Group Words by Last Letter
       List<String> wordsy =
    	        Arrays.asList("Java","Data","Scala","Kotlin");
       
       System.out.println(wordsy.stream().collect(Collectors.groupingBy(sd->sd.toUpperCase().charAt(sd.length()-1))));
       
       // Collectors.counting()
      // And count how many elements are in each group
     //  So instead of storing List inside Map, it stores count (Long).
       
    // //count Group Words by Last Letter 
       
      Map<Character,Long> l=wordsy.stream().collect(Collectors.groupingBy(sd->sd.toUpperCase().charAt(sd.length()-1),Collectors.counting()));
	
	System.out.println(l);
	
	
	System.out.println("============PARALLEL STREAM==========");
	
	//1️.Sum of Numbers (Parallel)
	
	List<Integer> parrSum= Arrays.asList(10, 20, 30, 40, 50);
	
	int sp=parrSum.parallelStream().mapToInt(z -> z.intValue()).sum();  //mapToInt(Integer::intValue) ye bhi chalega
	System.out.println(sp);
	
	int al=parrSum.parallelStream().mapToInt(z->z).reduce(0,(q,w) -> q+w);//reduce(Integer::sum)
	
	System.out.println(al);
	
	int sumo= parrSum.parallelStream().reduce(0, Integer::sum);
	System.out.println(sumo);
	
	
	//2️. Count Even Numbers
	
	List<Integer> parrEven= Arrays.asList(1,2,3,4,5,6,7,8);
	
	long eveno=parrEven.parallelStream().filter(x -> x % 2==0).count();
	
	System.out.println(eveno);
	
	long eveno1=parrEven.parallelStream().filter(x -> x % 2==0).collect(Collectors.counting());
	System.out.println(eveno1);
	
	
	//3.Find Maximum Number
	
	List<Integer> parrMax= Arrays.asList(5, 12, 9, 21, 3);
	//using reduce
	int maxo=parrMax.parallelStream().reduce((f,v) -> Integer.max(f, v)).get();
	
	System.out.println(maxo);
	
	int maxo1= parrMax.parallelStream().reduce(Integer.MIN_VALUE, (u,m) -> u>m?u:m);
	System.out.println(maxo1);
	
	int maxo2= parrMax.parallelStream().reduce(Integer::max).get();
	System.out.println(maxo2);
	
	//using max
	int maxo3=parrMax.parallelStream().max((j,lp) -> j-lp).get();
	System.out.println(maxo3);
	//max((j,lp) -> j.compareTo(lp)).get();
	//max(Integer::comapreTo).get();
	
	
	//4.Print With Thread Name (Prove Parallel Execution)
	
	List<Integer> list1 = Arrays.asList(1,2,3,4,5,6,7,8);
	
	list1.parallelStream().forEach(x -> {System.out.println(x + "->" + Thread.currentThread().getName());});
	System.out.println();
	list1.parallelStream().forEachOrdered(x -> {System.out.println(x + "->" + Thread.currentThread().getName());});
	
	
	System.out.println("=========OPTIONAL==============");
	
	List<String> opname = Arrays.asList("Amit","Sumit");
	
	Optional<String> nameOp=opname.stream().filter(z -> z.startsWith("Z")).findFirst();
	if(nameOp.isPresent()) {
	System.out.println(nameOp.get());
	}
	else {
		System.out.println("Value not found");
	}
	
	String nameOp0= opname.stream().filter(z -> z.startsWith("z")).findFirst().orElse("Default Value");
	System.out.println(nameOp0);
	
	//String nameOp1=opname.stream().filter(z -> z.startsWith("Z")).findFirst().get();
	//System.out.println(nameOp1);
	
	
	//Find first even number from list.
	
	
	List<Integer> listEven = Arrays.asList(1,3,5,7);
	
	int eveni=listEven.stream().filter(evena -> evena % 2==0).findFirst().orElse(-1);
	System.out.println(eveni);
	
	
	List<Integer> evenSum =Arrays.asList(1,2,3,4,5,6,7);
	
	int sums=evenSum.stream().filter(evenSum1 -> evenSum1 % 2==0).reduce(0,(as,b) ->as+b);
	
	int sumso=evenSum.stream().filter(evenSum1 -> evenSum1 % 2==0).mapToInt(x -> x.intValue()).sum();
	System.out.println(sums);
	System.out.println(sumso);
	
	
	
	
	System.out.println("=============interview question===========");
	
	//1. find the second highest number in the list.
	
	List<Integer> secH = Arrays.asList(2,4,5,2,8,9,7,11,33);
																			               //findFirst().orElse(-1);
	List<Integer> sech1=secH.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).limit(1).collect(Collectors.toList());
	System.out.println(sech1);
	                                                  //-> b-a     
	int sech2 = secH.stream().distinct().sorted((as,b) -> b.compareTo(as)).skip(1).findFirst().get();
	System.out.println(sech2);
	
	//2.count frequency of character in a string
	
	String countFre= "Trivananathumpuram";
	 	                                                                                                           //c -> c or    Function.identity()           
	Map<Character,Long> cntFre=countFre.toLowerCase().chars().mapToObj(c-> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	System.out.println(cntFre);
	
	//3.count frequency of Sentence in a Array
	
	String countFre1="java is good Java is bad JAva is awesome";                     //                    Function.identity()																		Map.Entry::getKey
	String Occu= Arrays.stream(countFre1.split(" ")).map(String::toLowerCase).collect(Collectors.groupingBy(sq->sq,Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(v -> v.getKey()).orElse("No word found");
	System.out.println("Occu = " + Occu);	
	
	Map.Entry<String,Long> Occu1= Arrays.stream(countFre1.split(" ")).map(String::toLowerCase).collect(Collectors.groupingBy(sq->sq,Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
	System.out.println(Occu1);
	
	//4.Find Duplicate Elements
	
	List<Integer> numDup = Arrays.asList(2,3,4,5,6,3,2,5,6,7);
	
	List<Integer> Dupnum=numDup.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(x -> x.getValue()>1).map(x -> x.getKey()).collect(Collectors.toList());	
	System.out.println(Dupnum);
	
	Set<Integer> seen = new HashSet<Integer>();
	
	Set<Integer> dupSeen = numDup.stream().filter(z -> !seen.add(z)).collect(Collectors.toSet());
	System.out.println(dupSeen);
	System.out.println();
	//5.Reverse Each word in Sentence
	
	String revSenten="java is good Java is bad JAva is awesome";  
	
	String revs=Arrays.stream(revSenten.split(" ")).map(c -> new StringBuilder(c).reverse().toString() ).collect(Collectors.joining(" "));
	System.out.println(revs);
	
	String revOFrev= Arrays.stream(revs.split(" ")).reduce((k,lp) -> lp +" " + k).orElse("");
	System.out.println(revOFrev);

	//6.Find theLargest String
	
	List<String> largStr=Arrays.asList("amy","sumit","kitesy");
	
	String lar=largStr.stream().max((s1,k)-> s1.length()-k.length() ).orElse("Not found");
	System.out.println(lar);
	
	String lar1 = largStr.stream().max(Comparator.comparing(s2->s2.length())).get();
	System.out.println(lar1);
	System.out.println();
	
	//7.Sort strings by length
	List<String> lar2=largStr.stream().sorted(Comparator.comparingInt(String::length).reversed()).collect(Collectors.toList());
	lar2.forEach(System.out::println);
	
	List<String> lar3=largStr.stream().sorted((s1,s2) -> s2.length()-s1.length()).collect(Collectors.toList());
	System.out.println(lar3);
	
	}
}
