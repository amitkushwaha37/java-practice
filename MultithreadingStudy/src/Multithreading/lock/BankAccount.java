package Multithreading.lock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.*;

public class BankAccount {

	private int balance = 100;

	private final Lock lock = new ReentrantLock();

	// public synchronized void withdraw(int amount) { // for execute one by one but
	// if 1 thread only take much time that why we are going to do extrinsic (manually lock)on
	// below line by removing synchrozied
	public void withdraw(int amount) {
		System.out.println(Thread.currentThread().getName() + " attempting to withdraw = " + amount);
		try {
			if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
				if (balance >= amount) {
					try {
						System.out.println(Thread.currentThread().getName() + " proceeding with withdraw");
						Thread.sleep(3000);
						balance -= amount;
						System.out.println(Thread.currentThread().getName() + " complete withdraw. Remaining Balance " + balance);
					} catch (Exception e) {
						Thread.currentThread().interrupt();
					}
					finally {
						lock.unlock();
					}
				} else {
					System.out.println(Thread.currentThread().getName() + " insufficient balance");

				}
			}
			else {
				System.out.println(Thread.currentThread().getName() + " Could not acquire the lock will try again later");
			}
		} catch (Exception e) {
			Thread.currentThread().interrupt();
		}
	}
}
