package String;

//------How to make our own class Immutable--

//Step 1: Make the class as final
//Step 2:Make the data members as private and final
//step 3: Create only getter method for accessing the member


final class Student{
	final private int rollno;
	final private String name;
	
	public Student(int rollno, String name){
		this.rollno = rollno;
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "rollno:"+ rollno +" ||"+ " name:" + name + " ";
	}
	public int getRollno() {
		return rollno;
	}
	public String getName() {
		return name;
	}
}
public class P31_string_Immuatble {
	public static void main(String[] args) {
		Student s1 = new Student(1,"sumit");
		System.out.println(s1);
	}

}
	