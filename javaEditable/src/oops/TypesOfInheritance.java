	package oops;

//Java Inheritance Types
//Below are the different types of inheritance which are supported by Java.
//
//		1-Single Inheritance
//		2-Multilevel Inheritance
//		3-Hierarchical Inheritance
//		4-Multiple Inheritance
//		5-Hybrid Inheritance

// 1_ Single Inheritance

//class Human {
//	String name(String name) {
//		String name1 = name;
//		return name1;
//	}
//}
//class Ambani extends Human{
//	String address(String address) {
//		String address1 = address;
//		return address1;
//	}
//}
//
//public class TypesOfInheritance {
//
//	public static void main(String[] args) {
//		
//		Ambani a = new Ambani();
//		String b = a.address("Mumbai");
//		System.out.println(b);
//		
//		
//		Human h = new Human();
//		System.out.println(h.name("Amit"));
//		
//		System.out.println(a.name("Sumit"));
//		
//		Human k = new Ambani();
//		System.out.println(k.name("Raj"));
//		
//		
//		Ambani j = (Ambani)k;
//		String g = j.address("Airoli");
//		String l = j.name("Haa");
//		System.out.println(g + " " + l);
//	}
//
//}




  //multiple inheritance
interface Parent {
	default void show() {
		System.out.println("A");
	}
}

interface Child {
	default void show() {
		System.out.println("B");
	}
}

class baby implements Parent,Child{

	
}
class TypesOfInheritance {
	public static void main(String[] args) {
		baby b = new baby();
		b.show();
		
//		Parent p = new baby();
//		p.show();
//		
//		Child d = new baby();
//		d.show();
	}
	
	
}


		
			
			
		
