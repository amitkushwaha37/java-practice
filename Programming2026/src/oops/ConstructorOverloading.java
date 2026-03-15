package oops;


class test{
	
	int id;
	String name;
	double sal;
	
	test(){
		System.out.println("No -arg");
	}
	
	test(int id){
		this();
		this.id=id;
		System.out.println("1fa");
	}
	
	test(int id, String name){
		this(id);
		this.name=name;
		System.out.println("2fa");
	}
	test(int id, String name, double sal){
		this(id,name);
		this.sal=sal;
		System.out.println("3fa");
	}
	
}


public class ConstructorOverloading {

	public static void main(String[] args) {
		test t = new test(10,"amit", 88.3);
		
		System.out.println(t.id);
		System.out.println(t.name);
		System.out.println(t.sal);

	}

}
