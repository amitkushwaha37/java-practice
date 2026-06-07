package Interview;

//Online Java Compiler
//Use this editor to write, compile and run your Java code online
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.Comparator;


class Employee1{
 int id;
 String name;
 double salary;
 
 Employee1(int id, String name, double salary){
     this.id=id;
     this.name=name;
     this.salary=salary;
 } 
     public double getSalary(){
         return salary;
     }
     
     public String toString(){
         return id + "= id " + name +" = name " + " = " + salary + " = salary"  ;
     }
}
class SalarySortedor2ndhighest {
 public static void main(String[] args) {
    
    List<Employee1> emp = Arrays.asList(new Employee1(1,"amit", 9000), new Employee1(2,"sumit", 7000),new Employee1(3,"akshay", 8000),new Employee1(4,"supriya", 5000));
    
   List<Employee1> rt =emp.stream().distinct().sorted(Comparator.comparing(Employee1::getSalary).reversed()).skip(1).limit(1).collect(Collectors.toList());
   rt.forEach(System.out::println);
   
   Employee1 sal =emp.stream().distinct().sorted(Comparator.comparing(Employee1::getSalary).reversed()).skip(1).findFirst().orElse(null);
   
    System.out.println(sal);
 }
}
