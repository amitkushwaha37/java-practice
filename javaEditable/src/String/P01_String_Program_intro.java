package String;

public class P01_String_Program_intro {

	public static void main(String[] args) {
		String s1 = "Rahul";
		String s2 = "java";
		System.out.println(s1 == s2);
		
		String s3 = new String("Rahul");
		String s4 = new String("Rahul");
		System.out.println(s3);
		System.out.println(s3 == s4);
		
		System.out.println(s1.equals(s3));
		System.out.println(s3.intern().equals(s4.intern()));
		
	}

}
