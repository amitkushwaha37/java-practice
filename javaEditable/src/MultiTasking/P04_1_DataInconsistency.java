package MultiTasking;

import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

//--------------Data INCONSISTENCY----------

//   Multiple threads executing same object simultaneously is known as data inconsistency

// --------------SYNCHRONIZATION----

//   Synchronization is used to avoid data inconsistency occurred by interference of multiple
//    thread on the same object.
//   To achieve synchronization the methods should be prefix with synchronized keywords.

// ----Disadvantages of synchronization 

//  1.Only one thread can access the synchronized block of an object if there are many other threads 
//  who has to access block for the same object they go to wait stage.
//  2.In synchronization we generally come across situation such as 

//      a.starvation-
//			 	Starvation describes the situation where a thread is unable to access a object and  is unable 
//			to gain any progress this happens when shared resources are made unavailable for a very
//      	long time by a high priorities threads this stage is known as starvation
//     
//      b.deadlock-
//					Deadlock describes the situation where two or more threads are blocked forever and the 
//				waiting period is infinite.

//    -Interthread communication--->
//				Interthread communication is used to avoid deadlock where the thread will communicate with
//          each other using object class methods such as a.wait() b.wait(long c.wait(long,int) d.notify() e.notifyAll()

//          a.wait();
//					This method is a non-static method present inside object class. the thread on which
//				this method is called goes to waiting stage until notify() or notifyAll() is called by some other thread

//          b.wait(long);
//      		this method also move the thread to waiting stage for a specific amount of time.

//          d.notify();
//					this method is used to wake up the thread which is is waiting stage due to called of 
//			`	wait method .this method is used to wake up only one thread for all the threads we 
//				have to use notifyAll() 
// 
//         NOTE---> All this method can be used only in synchronized block



public class P04_1_DataInconsistency {

	String s = "Mango";
	String path = "C:\\Users\\amitk\\OneDrive\\Desktop\\Output.txt";
	
	public void writeIntoFile() throws FileNotFoundException, InterruptedException{
		FileOutputStream fos = new FileOutputStream(path);
		PrintWriter pw = new PrintWriter(fos);
		
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			pw.write(ch);
			Thread.sleep(2500);
			System.out.println("Printing....");
		}
		pw.flush();
	}
	public void modifyData(String s) {
		this.s = s;
	}
}


