package Revision_19122025.loop;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;


public class Q2_Forloop{
	
	private  int counter =0;
	
	public void increments(){
		counter++;
	}
	
	public int getCounter(){
		return counter;
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		Q2_Forloop q= new Q2_Forloop();
		
		Thread t = new Thread(() -> { 
			for(int i = 0 ; i< 1000; i++) 
				q.increments();
		});
		
		Thread t1 = new Thread(() -> { 
			for(int i = 0 ; i< 1000; i++) 
				q.increments();
		});
		t.start();
		t1.start();
		t.join();
		t1.join();
		
		System.out.println(q.getCounter());
	}
}