package String;

public class P01_String_Program_intro {

	public static void main(String[] args) {


		String a= "amit";
		String b ="amit";
		System.out.println(a==b);
		System.out.println(a.equals(b));
	
		String c= new String("amit");
		String d = new String("amit");
		System.out.println(b==c);
		System.out.println(b.equals(c));
		System.out.println(c==d);
		System.out.println(c.equals(d));
		System.out.println(c.intern().equals(d.intern()));

	}

}
