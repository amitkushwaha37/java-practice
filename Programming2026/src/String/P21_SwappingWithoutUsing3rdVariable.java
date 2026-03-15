package String;

public class P21_SwappingWithoutUsing3rdVariable {

	public static void main(String[] args) {
		String a = "hello";
		String b = "world";
		System.out.println("before swapping");
		
		a= a.concat(b);
		System.out.println(a);
		b= a.substring(0, a.length()-b.length());
		System.out.println(b);
		a= a.substring(b.length());
		System.out.println(a);
	}

}
