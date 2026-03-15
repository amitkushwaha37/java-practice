package Object;


class Student {
	int id;
	
	Student(int id){
		this.id = id;
	}
	
	@Override
	public boolean equals(Object o) {
		
		Student s = (Student) o;
		
		return this.id==s.id;
	}
}
public class P1_Equals {

	public static void main(String[] args) {
		
		Student s1 =new Student(10);
		System.out.println(s1);
		Student s2 =new Student(10);
		System.out.println(s2);
		System.out.println(s1.equals(s2));

	}

}
