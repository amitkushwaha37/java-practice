package Multithreading.lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantExample {
	
/*	ReentrantLock is a Java class (in java.util.concurrent.locks) that 
	provides an advanced, flexible locking mechanism compared to 
	synchronized keyword.It allows a thread to acquire the 
	same lock multiple times (re-enter), supports interruptible locking, 
	timed locking, and fairness policies. */
	
	/* Why is it called “Reentrant”?
- Because the same thread can acquire the lock multiple times without 
getting blocked.
Example:
A method calls another method that uses the same lock → no deadlock.*/
	
/*  Key Features (Interview Points)
1️:- Re-entrancy
Same thread can lock multiple times → internal counter maintained.

2️:- Interruptible lock acquisition
lockInterruptibly() allows a thread to be interrupted while waiting.

3️:- Timed locking
You can try to acquire lock with timeout:
tryLock(5, TimeUnit.SECONDS)

4️:- Fairness policy
You can choose a fair lock that gives lock to the longest-waiting thread.
ReentrantLock lock = new ReentrantLock(true); // fair lock

5️:-Manual unlocking
Unlike synchronized, you must explicitly release the lock using unlock().

📝 Simple Example
ReentrantLock lock = new ReentrantLock();

lock.lock();                // acquire
try {
    // critical section
} finally {
    lock.unlock();          // release
}

🚀 One-Line Interview Summary

“ReentrantLock is a more powerful and flexible alternative to synchronized,
 offering re-entrancy, interruptible and timed lock acquisition, 
 and fairness control.”*/
	
	private final Lock lock = new ReentrantLock();
	
	public void outerMethod() {
		lock.lock();
		//lock.lockInterruptibly(); 
		//1:- "lock.lockInterruptibly() is like a lock that says: ‘I will wait, but if someone interrupts me, I won’t get stuck — I’ll exit immediately.’"
	/*2:-	lock.lockInterruptibly() lets a thread acquire a lock but 
		still remain responsive to interrupts while waiting. 
		If the thread is interrupted before the lock is acquired, 
		it throws InterruptedException instead of waiting forever." */
		
		try {
			System.out.println("Outer Method");
			innerMethod();
		}finally {
			lock.unlock();
		}
	}

	private void innerMethod() {
		lock.lock();
		try {
			System.out.println("inner lock");
			
		}
		finally {
			lock.unlock();
		}
		
	}
	
	public static void main(String[] args) {
		ReentrantExample rl = new ReentrantExample();
		rl.outerMethod();
	}
}
