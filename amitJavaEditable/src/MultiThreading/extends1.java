package MultiThreading;


class MyThread extends Thread{
	
	public void run() {
		System.out.println("run is running");
	}
	
}


public class extends1 {

	public static void main(String[] args) {
System.out.println("main start");
		MyThread mt = new MyThread();
		mt.start();
		System.out.println("main stop");
		
		
	}

}
