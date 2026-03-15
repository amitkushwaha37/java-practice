package Object;


class SharedResources{
	
	private int data;
	private boolean hasData;
	
	public synchronized void Produce(int value) {
		while(hasData) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		data = value;
		hasData = true;
		System.out.println("produce :-" +  value);
		notify(); 
		
	}
	
	public synchronized int Consume() {
		while(!hasData) {
			try {
				wait();
			}catch(InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		hasData = false;
		notify();
		System.out.println("Consume :-" +  data );
		return data;
		
	}
	
}

class Producer implements Runnable {
	
	private SharedResources resources;
	
	public Producer(SharedResources resources) {
		this.resources=resources;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			resources.Produce(i);
			
		}
	}
}

class Consumer implements Runnable{
	
	private SharedResources resources;
	
	public Consumer(SharedResources resources) {
		this.resources = resources;
	}
	

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			  resources.Consume();
			
		}
		
	}
	
}



public class P5_wait_notify_notifyAll {

	public static void main(String[] args) {
		
		SharedResources resources = new SharedResources();
		Thread produce = new Thread(new Producer(resources));
		Thread consumer = new Thread(new Consumer(resources));
		
		produce.start();
		consumer.start();
	}

}
