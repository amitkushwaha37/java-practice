package TypeCasting;

public class typeCasting {

	public static void main(String[] args) {
		//widening
		int a= 10;
		long l = a;
		System.out.println(l);
		float f= a;
		System.out.println(l);
		double d=a;
		System.out.println(d);
		
		//Narowing
		
		double da=86;
		float fa= (float) da;
		System.out.println(fa);
		long la =(long) fa;
		System.out.println(la);
		int ia= (int)la;
		System.out.println(ia);
		char ch= (char)ia;  //ascii
		System.out.println(ch);

	}

}
