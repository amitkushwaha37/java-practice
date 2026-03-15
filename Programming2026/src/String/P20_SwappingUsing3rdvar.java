package String;

public class P20_SwappingUsing3rdvar {

	public static void main(String[] args) {
		String a = "hello";
		String b = "world";
		System.out.println("before swapping");
		
		String c = a;
		a=b;
		b=c;

		System.out.println(a);
		System.out.println(b);
	}

}
