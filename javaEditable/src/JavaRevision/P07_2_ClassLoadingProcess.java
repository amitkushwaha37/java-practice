package JavaRevision;

public class P07_2_ClassLoadingProcess {

	int age;
	String name;
	
	{
		System.out.println(age);
		System.out.println(name);
	}
	{
		System.out.println("hello");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		P07_2_ClassLoadingProcess ref = new P07_2_ClassLoadingProcess();
	}
}
