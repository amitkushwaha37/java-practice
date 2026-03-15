package Multithreading;

public class P05_ThreadPriority extends Thread {
	
	public P05_ThreadPriority(String name) {
		super(name);
	}

	@Override
	public void run() {
		for(int i =0 ; i< 5; i++) {
			String a="";
			for(int j =0; j<10000 ; j++) {
				a+="a";
			}
			
			System.out.println(Thread.currentThread().getName() + " - Priority " + Thread.currentThread().getPriority() + " - Count = "+ i); 
				try {	
					Thread.sleep(100);
				}
				catch(Exception e) {
					
				}
		}
	}
	
	public static void main(String[] args) {
		P05_ThreadPriority p5 = new P05_ThreadPriority("LV");
		P05_ThreadPriority p05 = new P05_ThreadPriority("MP");
		P05_ThreadPriority p005 = new P05_ThreadPriority("HP");
		p5.setPriority(Thread.MIN_PRIORITY);
		p05.setPriority(Thread.NORM_PRIORITY);
		p005.setPriority(Thread.MAX_PRIORITY);
		p5.start();
		p05.start();
		p005.start();
		
	}

}
