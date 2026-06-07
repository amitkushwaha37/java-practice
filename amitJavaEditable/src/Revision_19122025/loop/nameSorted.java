package Revision_19122025.loop;

import java.util.*;
import java.util.stream.*;

class Employee {
    String name;
    String department;
    double salary;

    // Constructor
    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }
}

public class nameSorted {
    public static void main(String[] args) {

        List<Employee> list = Arrays.asList(
            new Employee("Amit", "IT", 60000),
            new Employee("Rahul", "HR", 40000),
            new Employee("Neha", "IT", 70000),
            new Employee("Priya", "HR", 80000),
            new Employee("Karan", "IT", 55000),
            new Employee("KP", "EJC", 56000),
            new Employee("ZP", "JEC", 58000)
        );
        
   Map<String,List<Employee>> named  =   list.stream().filter(s -> s.getSalary() >50000).collect(Collectors.groupingBy(Employee::getDepartment,TreeMap::new,Collectors.collectingAndThen(Collectors.toList(), names -> names.stream().sorted(Comparator.comparing(Employee::getName).reversed()).collect(Collectors.toList()))));
   
   
   named.forEach((dep, employee) -> { 
	   System.out.print(dep + "-");
	   employee.forEach(nam -> System.out.println(nam.getName() + "- "+ nam.getSalary()));
   });
   
   
   list.stream().filter(nam -> "IT".equals(nam.getDepartment())).filter(sal ->sal.getSalary() >50000).sorted(Comparator.comparing(Employee::getName)).forEach(a -> System.out.println(a));
   
   System.out.println(named);
    }
}