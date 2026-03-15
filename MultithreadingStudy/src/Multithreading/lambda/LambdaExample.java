package Multithreading.lambda;

public class LambdaExample {

	public static void main(String[] args) {
				
		Thread t = new Thread(() -> System.out.println("hello"));
		t.start();

	}

}
