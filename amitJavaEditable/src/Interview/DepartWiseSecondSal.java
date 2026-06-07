package Interview;

import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;

class Employee {
	int id;
	String dept;
	double salary;

	Employee(int id, String dept, double salary) {
		this.id = id;
		this.dept = dept;
		this.salary = salary;
	}

	public String getDept() {
		return dept;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", dept=" + dept + ", salary=" + salary + "]";
	}

	
}

class DepartWiseSecondSal {
	public static void main(String[] args) {

		List<Employee> emp = Arrays.asList(new Employee(1, "HR", 9000), new Employee(2, "HR", 7000),
				new Employee(3, "TECH", 8000), new Employee(4, "TECH", 5000),new Employee(5, "TECH", 98));

		//second highest
		Map<String, Double> yes = emp.stream().collect(Collectors.groupingBy(Employee::getDept,
				Collectors.mapping(Employee::getSalary,
						Collectors.collectingAndThen(Collectors.toList(), salaries -> salaries.stream().distinct()
								.sorted(Comparator.reverseOrder()).findFirst().orElse(null)))));
		System.out.println(yes);
		
		System.out.println("=============");
		
		//highest
		Map<String,Employee> rf=emp.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.collectingAndThen(Collectors.toList(), sal -> sal.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).findFirst().orElse(null))));
		rf.forEach((dep,sal) ->System.out.println(dep + "="+ sal.getSalary()));
	
		System.out.println();
		Map<String,List<Employee>> ut=emp.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.collectingAndThen(Collectors.toList(), sal -> sal.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).collect(Collectors.toList()))));
		
		System.out.println(ut);
		ut.forEach((dep,sal) -> {System.out.println(dep); sal.forEach(e -> System.out.println(e.salary)); });
		
		
		///using maxby
	Map<String,Optional<Employee>>jk	=emp.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
	System.out.println("Max =" + jk);
	
	// count ALL ,DEPARTMENT MORE THAN 2 EMPLOYEE
	
List<String> jl=	emp.stream().collect(Collectors.groupingBy(Employee::getDept,Collectors.counting() )).entrySet().stream().filter(s -> s.getValue()>2).map(d -> d.getKey()).collect(Collectors.toList());
	System.out.println(jl);
	}
}