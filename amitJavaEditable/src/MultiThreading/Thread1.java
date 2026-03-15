package MultiThreading;


class Thread2 extends Thread{
	public void run() {
		for(int i= 20; i>=1; i--) {
			System.out.println("Run :" + i);
		}
	}
}



public class Thread1 {

	public static void main(String[] args) {
		 System.out.println("main start");
		Thread2 t = new Thread2();
//		   t.start();      //      start & run   concurrent flow
//		   System.out.println("\nmain stop");
//		   t.run();
		        
		        
		        //  use comment to use this flow 
		        
		        
		        t.run();
		    	t.start();      //     run & start   Sequential flow
		    	System.out.println("main stop");
				
	}

}
