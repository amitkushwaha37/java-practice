package JavaRevision;

public class P04_2_unicorn extends horse {
	int speed;
	P04_2_unicorn(String breeds, int age, int speed) {
		super(breeds, age);
		this.speed = speed;
	}

	public static void main(String[] args) {
		animal a = new P04_2_unicorn("american",34,999);//upcasting
		P04_2_unicorn c = (P04_2_unicorn)a;//downcasting
		System.out.println(c.getAge());
		System.out.println(c.get);
	}

}
