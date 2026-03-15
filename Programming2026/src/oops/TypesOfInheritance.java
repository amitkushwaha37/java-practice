package oops;


//1.Single Inheritance

class parent{
	
	public void money() {
		System.out.println("dad money");
	}
}
class child extends parent{
	public void car() {
		System.out.println("my car");
	}
	
}

//2.Multiple Inheritance

interface big{
	public default void show() {
		System.out.println("A");
	}
}
interface small{
	public default void show() {
		System.out.println("B");
	}
}

class medium implements big,small{
	
	public void show() {
		System.out.println("medium");
	}
}


public class TypesOfInheritance {

	public static void main(String[] args) {
		parent p = new parent();
		p.money();
		
		child c= new child();
		c.money();
		c.car();
		
		parent pc = new child();
		pc.money();
		
		child ch = (child)pc;
		ch.car();
		ch.money();
		
		big b = new medium();
		b.show();
		
		small s = new medium();
		s.show();

	}

}
