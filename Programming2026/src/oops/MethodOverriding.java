package oops;

class animals{
	void talking() {
		System.out.println("start");
	}
}

class cat extends animals{
	void talking() {
		System.out.println("meow");
	}
}


public class MethodOverriding {

	public static void main(String[] args) {
		animals a = new animals();
		a.talking();
		animals an = new cat();
		an.talking();
		
		cat c = (cat) an;
		c.talking();

	}

}
