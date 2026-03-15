package Java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;


//Get all even numbers from a list
public class StreamApi {
	public static void main(String[] args) {
		
		List<Integer> integers = new ArrayList<Integer>(Arrays.asList(3, 5, 2, 7, 6, 9, 1, 10, 13));
		
		integers.stream().filter(n -> n %  2 == 0).forEach(System.out::println);
	}
}

//Convert a list of names to uppercase
//public class StreamApi{
//	public static void main(String[] args) {
//        List<String> names = Arrays.asList("sumit", "rahul", "kushwaha");
//        
//        List<String> upperCase = names.stream().map(String::toUpperCase).collect(Collectors.toList());
//        System.out.println(upperCase);
//	}
//}

//Sort a list of numbers in ascending order
//public class StreamApi{
//	public static void main(String[] args) {
//        List<String> names = Arrays.asList("sumit", "rahul", "kushwaha");
//        
//        List<String> sort = names.stream().sorted().collect(Collectors.toList());
//        System.out.println(sort);
//	}
//}

//Get first 3 elements & skip first 2 elements from a list
//public class StreamApi {
//    public static void main(String[] args) {
//        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
//        numbers.stream().limit(3).forEach(System.out::println);
//        
//        System.out.println("-------------");
//        numbers.stream().skip(2).forEach(System.out::println);
//    
//    }
//}

//Find the sum of all numbers in a list
//public class StreamApi{
//	public static void main(String[] args) {
//		
//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
//        int sum = numbers.stream().reduce(0, (a,b) -> a+b);
//        System.out.println(sum);
//	}
//}

//Convert a list into a Set
//public class StreamApi{
//	public static void main(String[] args) {
//		
//        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
//        
//        Set<Integer> convert = numbers.stream().collect(Collectors.toSet());
//        
//        System.out.println(convert);
//	}
//}

//Count the number of elements greater than 10
//public class StreamApi{
//	public static void main(String[] args) {
//        List<Integer> numbers = Arrays.asList(5, 15, 25, 35, 45);
//        
//        long count = numbers.stream().filter(n -> n > 10).count();
//        System.out.println(count);
//	}
//}

//Get the first available product from a list
//public class StreamApi{
//	public static void main(String[] args) {
//      List<String> products = Arrays.asList("Laptop", "Phone", "Tablet");
//		
//		Optional<String> optional = products.stream().findFirst();
//		
//		optional.ifPresent(System.out::println);
//	}
//}
//
//
//class Employee {
//    String name;
//    String department;
//
//    Employee(String name, String department) {
//        this.name = name;
//        this.department = department;
//    }
//    
//    @Override
//    public String toString() {
//    	// TODO Auto-generated method stub
//    	return name + " (" + department + ")";    }
//}
//
//public class StreamApi {
//    public static void main(String[] args) {
//        List<Employee> employees = Arrays.asList(
//            new Employee("Alice", "IT"),
//            new Employee("Bob", "HR"),
//            new Employee("Charlie", "IT"),
//            new Employee("David", "HR")
//        );
//
//        // Group employees by department
//        Map<String, List<Employee>> groupedByDept = employees.stream()
//            .collect(Collectors.groupingBy(emp -> emp.department));
//
//        System.out.println(groupedByDept);
//    }
//}












