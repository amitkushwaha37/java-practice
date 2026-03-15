package Multithreading.Synco;

public class Counter {
	
	private int count = 0;
	
	public synchronized void increment() {  // for individual remove synchronized from this line
		count++;
		//indivadual thread
//		synchronized(this) {
//			count++;
//		}
		
	}
	
	public int getCount() {
		return count;
	}
}
