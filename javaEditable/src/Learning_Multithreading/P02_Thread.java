package Learning_Multithreading;

//2. Write a Java program that creates two threads to find and print even and odd numbers from 1 to 20.

class My_Runnable implements Runnable{
	@Override
	public void run() {
		System.out.println("Hello World");
	}	
}

public class P02_Thread {
	public static void main(String[] args) {
		
		Thread thread = new Thread(new My_Runnable());
		thread.start();
	}
}

