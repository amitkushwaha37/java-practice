package oops;

public class Shadowing {

	String name="amit";
	
	class innershawdo{
		String name ="ak";
		
		void display() {
			System.out.println(name);
			System.out.println(this.name);
			System.out.println(Shadowing.innershawdo.this.name);
			
			System.out.println(Shadowing.this.name);
		}
	}
	
	public static void main(String[] args) {
		Shadowing shadowing = new Shadowing();
		
		Shadowing.innershawdo obj = shadowing.new innershawdo();
		obj.display();

	}

}
