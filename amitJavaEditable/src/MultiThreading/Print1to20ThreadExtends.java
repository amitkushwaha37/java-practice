package MultiThreading;

class Print1to20 extends Thread{
	
	public void run() {
		System.out.println(" Thread is running");
		for(int i = 20; i >=1; i--) {
			System.out.println("run i = "+ i);
		}
	}
}

public class Print1to20ThreadExtends {

	public static void main(String[] args) {
        System.out.println("main start");
        Print1to20 pt = new Print1to20();
        pt.start();       // act as custom thread
        //  pt.run();              act as normal  

        	for(int i = 1; i<=20; i++) {
	System.out.println("Main i = "+ i );
}
        System.out.println("main stop");
	}

}
