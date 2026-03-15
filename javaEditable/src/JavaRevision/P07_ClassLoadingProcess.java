package JavaRevision;

public class P07_ClassLoadingProcess {
	
	static int a;
	static String name;
	
	static {
		System.out.println("hello");
	}
	public static void eat(){
		System.out.println("kha le");
	}
	public static void main(String[] args) {
		System.out.println(a);
		System.out.println(name);
		eat();
	}
}
