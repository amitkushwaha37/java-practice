package String;

public class P21_SwappingWithoutUsing3rdVariable {

	public static void main(String[] args) {
		String a = "pani";
		String b = "pur";
		//System.out.println("before swapping");
		//System.out.println("a - "+ a);
		//System.out.println("b - "+ b);
		a = a.concat(b);
		System.out.println("a = " +a);
		b = a.substring(0,a.length()-b.length());   // (0,)
		System.out.println("b" + " =" + b);
		a = a.substring(b.length());   
	     System.out.println("a =" + a);
		//System.out.println("After Swaping");
		//System.out.println("a - "+ a);
		//System.out.println("b - "+ b);
	}
}
