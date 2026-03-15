package MultiTasking;

// 2.By implementing Runnable Interface.

// ------------LIFE CYCLE OF A THREAD

//                 New	   start()
//                  |
//               Runnable
//                  |     \
//					|	   \
//					|	   / Waiting  sleep() wait()
//					|	  /
//            		|    /                 
//               Running
//                  |
//                Dent

//    1.New - this is a stage where a thread is created.
//    2. Runnable - When we call start method the thread goes go runnable stage where it is ready for execution.
//    3. Running Stage - When the thread is executing we say that tread is under running stage.
//    4. Waiting Stage -1). A thread which is under execution if interrupted by using methods such as sleep, wait the thread goes to wait stage.
//                    	2). A thread can also go to waiting stage if the required resource is not available
//    5. Dead Stage- Once the execution of a thread is successfully completed the thread goes to dead stage

public class P03_ByUsingRunnable implements Runnable{
	@Override
	public void run() {
		for(int i = 1;i <= 5;i++) {
			System.out.println(i);
		}
	}

	public static void main(String[] args) {
		P03_ByUsingRunnable ref = new P03_ByUsingRunnable();
		Thread t1 = new Thread(ref);
		Thread t2 = new Thread(ref);
		t1.start();
		t2.start();
	}

}
