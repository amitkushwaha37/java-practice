package oops;


class Shadowing {
    
	String name = "amit";
	
	class InnerShadowing{
		
		String name = " Sumit";
		
		void display() {
			System.out.println(name);
			System.out.println(this.name);
			
			System.out.println(Shadowing.InnerShadowing.this.name);
			System.out.println(Shadowing.this.name);
		}
	}
	
	public static void main(String[] args) {
		
		Shadowing ref = new Shadowing();
		
		Shadowing.InnerShadowing obj = ref.new InnerShadowing();
		
		obj.display();
	}
    
}
