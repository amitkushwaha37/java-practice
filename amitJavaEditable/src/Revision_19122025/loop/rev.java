package Revision_19122025.loop;

class Immu {
	private int id;
	private String name;
	
	public Immu(int id, String name) {
	
		this.id = id;
		this.name = name;
	}

	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}	
}

class Luffy {
	
	Immu immu;
	
	Luffy(Immu immu){
		this.immu=immu;
	}
		
	 @Override
	    public String toString() {
	        return "id := " + immu.getId() + " name - " + immu.getName();
	    }
}

public class rev{
	
	public static void main(String[] args) {
		
		Immu i = new Immu(0,"amit");
		Luffy l = new Luffy(i);
		
		System.out.println(l);
	
	}
}