package JavaRevision;

public class P05_Polymorphism {

	public static void add(float a , int b) {
		System.out.println(a+b);
	}
	public static void add(int a , double b) {
		System.out.println(a+b);
	}
	public static void add(float a , double b) {
		System.out.println(a+b);
	}
	public static void main(String[] args) {
		add(10.0f,20.5);
//		add(10.0);//creating confusion between float and int and double which it should exibit
		add(10,10.10);
	}

}
