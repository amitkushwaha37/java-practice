package Java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Employeee1 {
	int id;
	String name;
	double salary;
	public Employeee1(int id, String name, double salary) {
		
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employeee1 [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	
	
}

class Student1{
	
	int id;
	String depart;
	double salary;
	
	Student1(int id, String depart, double salary){
		this.id=id;
		this.depart=depart;
		this.salary=salary;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id=id;
	}
	
	public String getDepart() {
		return depart;
	}
	
	public void setDepart(String depart) {
		this.depart=depart;
	}
	
	public Double getSalary() {
		return salary;
	}
	
	public void setSalary(Double salary) {
		this.salary=salary;
	}
	
	public String toString() {
		return "id = " + id + " depart = " + depart + " salary = "+ salary;
	}
	
}


public class StreamInterview {

	public static void main(String[] args) {
		System.out.println("Salary Sorted----------------");
//sorted salary
		List<Employeee1> list = Arrays.asList(new Employeee1(1, "Amit", 123), 
											  new Employeee1(2, "Sumit", 456),
											  new Employeee1(3, "Akash", 679));
		
	List <Employeee1> a=list.stream().sorted(Comparator.comparing(Employeee1::getSalary).reversed()).collect(Collectors.toList());
	//List <Employeee1> a=list.stream().sorted((q,b) -> b.id - q.id).collect(Collectors.toList());
	a.forEach(System.out::println);
	
	System.out.println("Occurence-----and   1st non-occurence----------");
	
	String Occ = "asdgas";
	
	Map<Character,Long> co = Occ.chars().mapToObj(w-> (char) w).collect(Collectors.groupingBy(d -> d,LinkedHashMap::new, Collectors.counting()));
	Character co1 = co.entrySet().stream().filter(s -> s.getValue()==1).map(s->s.getKey()).findFirst().orElse(null);
	System.out.println(co1);
	
     System.out.println("3.count frequency of Sentence in a Array");
	
	String countFre1="java is good Java is bad JAva is awesome";   
	
	String occur = Arrays.stream(countFre1.split(" ")).map(String::toLowerCase).collect(Collectors.groupingBy(s -> s,Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(s ->s.getKey()).orElse("Not Found");
	System.out.println(occur);
	
	Map.Entry<String,Long> occur1 = Arrays.stream(countFre1.split(" ")).map(String::toLowerCase).collect(Collectors.groupingBy(s -> s,Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
	System.out.println(occur1);
	
	
	
	System.out.println("========Reverse Each word in Sentence===========");
	
	String revSenten="java is good Java is bad JAva is awesome";  
	
	String rev=Arrays.stream(revSenten.split(" ")).map(re -> new StringBuilder(re).reverse().toString()).collect(Collectors.joining(" "));
	System.out.println(rev);
	
	
	
	String revs = Arrays.stream(revSenten.split(" ")).reduce((first,second) -> second + " "+ first).orElse("");
	System.out.println(revs);
	String revere = Arrays.stream(revs.split(" ")).map(re -> new StringBuilder(re).reverse().toString()).collect(Collectors.joining(" "));
	System.out.println(revere);
	

//	 String s= "asdfgas";
//
//     Map<Character,Long> dist=s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c,Collectors.counting()));
//     System.out.println(dist);
//	
	System.out.println("----");
     String s= "asdfgas";

     Map<Character,Long> dist=s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c,Collectors.counting()));
     System.out.println("amy" +dist);
     Character singleChar = dist.entrySet().stream().filter(x -> x.getValue()==1).map(x->x.getKey()).findFirst().orElse(null);

     System.out.println(singleChar);
     
     System.out.println("oooooooooooo");
     List<Student1> data = Arrays.asList(new Student1(1, "HR",1000),
    		 							 new Student1(2, "HR",2000),
    		 							 new Student1(3, "HR",3000), 
    		 							 new Student1(4, "HR",4000),
    		 							 new Student1(5, "TECH",1000),
   		 							     new Student1(6, "TECH",2000),
   		 							     new Student1(7, "TECH",3030), 
   		 							     new Student1(8, "TECH",4000));
     
     
	 Map<String, Double> secHighSlay = data.stream().collect(Collectors.groupingBy(Student1::getDepart,Collectors.mapping(Student1::getSalary,Collectors.collectingAndThen(Collectors.toList(), salaries -> salaries.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null)))));
	 System.out.println(secHighSlay);
     
	 
	 
	 List<Integer> salaries = Arrays.asList(5000,7000,9000,7000,12000);
	 
	 Integer a1=salaries.stream().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().orElse(null);
	 //intervier write  
	 System.out.println(a1);
	 
	 
	 String text="java is good Java is bad JAva is awesome";  
	 
	 Map<String, Long> cnt = Arrays.stream(text.split(" ")).map(String::toLowerCase).collect(Collectors.groupingBy(s1 -> s1, Collectors.counting()));
	// System.out.println(cnt);
	 cnt.forEach((w,e) -> System.out.println(w + " -> "+ e));
	 
	 List<String> name = Arrays.asList("apple", "banana", "apple", "orange", "banana" ,"apple","pear");
	 
	 Map<String, Long> sench= name.stream().collect(Collectors.groupingBy(d -> d, Collectors.counting())).entrySet().stream().filter( e -> e.getValue() >1).collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue() ));
	 
	 System.out.println(sench);
	 
	 System.out.println("===============================================");
	 
	 Map<String, Integer> mapSort = Map.of(
			    "krishna", 16,
			    "neha", 20,
			    "varsha", 25,
			    "amit", 30
			);
	 
	Map<Integer,String> sk= mapSort.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toMap(s1 ->s1.getValue(), s1 -> s1.getKey()));
	 sk.forEach((d,f) -> System.out.println(d + " = " + f));
	 
	 System.out.println("=============================");
	 
	 List<Integer> nums = Arrays.asList(1,2,3,4,5,6);
	 
	 int sum = nums.stream()
			    .reduce(0, (a2,b) -> a2+b);
	 System.out.println(sum);
	 
	 
	int s8= nums.stream().max(Integer::compare).orElse(null);
	System.out.println(s8);
	 
	 
	}

}
