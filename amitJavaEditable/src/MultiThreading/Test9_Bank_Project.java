package MultiThreading;

class BankAccount{
	private long accNo;
	private String accName;
	private double balance;
	
	public BankAccount(long accNo, String accName, double balance){
		this.accNo=accNo;
		this.accName=accName;
		this.balance= balance;
	}
	
	public void deposit(double amt) {
		this.balance = this.balance + amt;
		System.out.println("Deposit amount = "+amt+" Updated Balance = "+ balance +" from Account No:- "+accNo );
		
	}
	public void withdraw(double amt) {
		this.balance = this.balance - amt;
		System.out.println("Withdraw amount = "+amt+" Updated Balance = "+ balance +" from Account No:- "+accNo);
		
	}
	public void currentBalnce() {
		System.out.println("Current Balance ="+ balance);
	}
	
	@Override
	public String toString() {
		return "BankAccount(accNo = " + accNo + ", accName = " + accName + ", balance = " + balance + ")";
	}
	
}


class DepositerRunnable implements Runnable{
	
	private BankAccount acc;
	private double amt;
	
	public DepositerRunnable(BankAccount acc, double amt) {
		this.acc = acc;
		this.amt = amt;
	}
	
	@Override
	public void run() {
		acc.deposit(amt);
	}
	
}

class WithdrawRunnable implements Runnable{
	
	private BankAccount acc;
	private double amt;
	
	public WithdrawRunnable(BankAccount acc, double amt) {
		this.acc = acc;
		this.amt = amt;
	}
	
	@Override
	public void run() {
		acc.withdraw(amt);
	}
	
}


public class Test9_Bank_Project {

	public static void main(String[] args) throws InterruptedException {

		BankAccount a1 = new BankAccount(123, "Amit", 50);
		BankAccount a2 = new BankAccount(1234, "AK",   500);
		BankAccount a3 = new BankAccount(12345, "Amy",  5000);
		
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		
//		a1.deposit(10);
//		a2.deposit(10);
//		a3.withdraw(10);;
//		
		
		DepositerRunnable d1 = new DepositerRunnable(a1, 30);
		DepositerRunnable d2 = new DepositerRunnable(a2, 30);
		WithdrawRunnable d3 = new WithdrawRunnable(a3, 30);
		
	     Thread t1 = new Thread(d1);
	     Thread t2 = new Thread(d2);
	     Thread t3 = new Thread(d3);
	     
	     t1.start();
	     t2.start();
	     t3.start();
	     
	     t1.join();
	     t2.join();
	     
	     
	   //  Thread.sleep(100);
	     
	     System.out.println(a1);
	     System.out.println(a2);
	     System.out.println(a3);
	     
		
	}

}
