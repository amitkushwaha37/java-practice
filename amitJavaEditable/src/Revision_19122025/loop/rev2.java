package Revision_19122025.loop;
import java.util.*;

// Same Student class (NO Comparable here)
class Student {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

	
    
    
}

// Step 1: Comparator for ID
//class SortById implements Comparator<Student> {
//
//    @Override
//    public int compare(Student s1, Student s2) {
//
//        return s1.id - s2.id; // ascending by id
//    }
//}

// Step 2: Comparator for NAME
class SortByName implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {

        return s1.name.compareTo(s2.name); // alphabetical
    }
}

public class rev2 {
    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();
        list.add(new Student(3, "Amit"));
        list.add(new Student(1, "Rahul"));
        list.add(new Student(2, "Neha"));

        // Sort by ID
//stage one old way //  Collections.sort(list, new SortById());
//stage 2  // Collections.sort(list, (s1,s2) -> s1.id - s2.id);  //for this SortById not required because is handled in this lambda version SAM
       //stage 3 
        list.sort((s1,s2) -> s1.id - s2.id);
        
       for(Student s: list) {
    	   System.out.println(s.id + " = " + s.name);
       }
        
        // Sort by NAME
       // Collections.sort(list, new SortByName());
    }
}
