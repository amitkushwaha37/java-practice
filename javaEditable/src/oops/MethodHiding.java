package oops;


// method hiding -- early binding - compile time - static 

class HeadQuarter {
	int i =10;
	static void announs() {
		System.out.println(" Super");
	}
}

class Branch extends HeadQuarter{
	int i = 20;
	static void announs() {
		System.out.println("sub");
	}
}
	  

public class MethodHiding {
    public static void main(String[] args) {
    	HeadQuarter h = new HeadQuarter();
    	h.announs();
    	System.out.println(h.i);
    	
    	Branch b = new Branch();
    	b.announs();
    	System.out.println(b.i);

    	
    	HeadQuarter n = new Branch();//upcasting
    	n.announs();
    	System.out.println(n.i);
    	
    	Branch k = (Branch)n; // Downcast
    	k.announs();
    	System.out.println(k.i);

    }
}


