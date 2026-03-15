package Multithreading.lambda;


interface Student{
	public String getBio(String name);
}


//class Engineering implements Student{
//
//	@Override
//	public String getBio(String name) {
//		
//		return name + " is Engineering Student";
//	}
//	
//}

 public class LambdaTest {

	public static void main(String[] args) {
		//Engineering eng = new Engineering();
		//anoymousclass
		Student engStudent = new Student() {
			//long way
			@Override
			public String getBio(String name) {
				
				return name + " is Engineering Student";
			}
		};
		// lambda short way 
		Student lawStudent = name -> name + " is law Student"; 
		 	String name1 = lawStudent.getBio("Amit");
		 	System.out.println(name1);
		String name = engStudent.getBio("Amit");
		System.out.println(name);
		
	}

}
