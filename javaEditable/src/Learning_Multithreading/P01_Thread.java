package Learning_Multithreading;

//1. Write a Java program to create a basic Java thread that prints "Hello, World!" when executed.
public class P01_Thread extends Thread{
	@Override
	public void run() {
		System.out.println("Hello Wolrld");
	}
	
	public static void main(String[] args) {
		P01_Thread thread = new P01_Thread();
		thread.start();
		
	}
}	
