package String;

public class P20_SwappingUsing3rdvar {

	public static void main(String[] args) {
		String a = "hello";
		String b = "world";
		System.out.println("before swapping");
		System.out.println("a - "+ a);
		System.out.println("b - "+ b);
		String c = a;
		a = b;
		b = c;
		System.out.println("After Swaping");
		System.out.println("a - "+ a);
		System.out.println("b - "+ b);
		
	}

}
