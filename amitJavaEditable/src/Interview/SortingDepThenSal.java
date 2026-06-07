package Interview;

import java.util.*;

record Employeed(int id, String name, String dept, Double sal) {

};

class SortingDepThenSal {
	public static void main(String[] args) {

		List<Employeed> sortEmp = Arrays.asList(new Employeed(1, "Amit", "IT", 50000.0),
				new Employeed(2, "Rahul", "HR", 40000.0), new Employeed(3, "Neha", "IT", 60000.0),
				new Employeed(4, "Priya", "Finance", 45000.0));

	List<Employeed> list = sortEmp.stream().sorted(Comparator.comparing(Employeed::dept).thenComparing(Employeed::sal).reversed())
				.toList();

	

	}
}