package Java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@FunctionalInterface
interface custom{
	int add(int x, int y);
	
	default String jim(String s) {
		return "start string";
	}
	
	static double multiply(int a, int b) {
		return a * b;
	}
}

class manual implements custom{

	@Override
	public int add(int x, int y) {
		
		return x + y;
	}
	
	@Override
	public String jim(String s) {
	String result =	custom.super.jim(s);
		return result+" -> start string of manual";
	}
	
}

class Comparators{
	int id;
	String name;
	public Comparators(int id, String name) {
		
		this.id = id;
		this.name = name;
	}
	
	  // overriding toString()
    @Override
    public String toString() {
    		
        // return meaningful data instead of memory reference
        return "id = " + id + ", name = " + name;
    }
	
}

class compocs implements Comparator<Comparators>{
	
	@Override
	public int compare(Comparators c, Comparators cs) {
		return c.id - cs.id;
	}
}					

public class Lambda_Functional_default_staticExp {

	public static void main(String[] args) {
	//	1.with Runnable
		//Runnable r= () -> System.out.println("Thread work");
		Thread t = new Thread(() -> System.out.println("Thread work"));
		t.start();
		
		new Thread(() -> System.out.println("Thread work")).start();;
		System.out.println("=======================");
		// 2.) using functional inteface
		//custom c = (x,y) -> System.out.println(x+y);// for void
	//	c.add(10, 20);
		
		// for int means if return
		custom cu = (x,y) -> x+y;
	System.out.println(	cu.add(10, 20));
System.out.println("================================");
	//3.) Comparator
	List<Comparators> compo = new ArrayList<>();
	compo.add(new Comparators(37, "ak"));
	compo.add(new Comparators(32, "bl"));
	compo.add(new Comparators(30, "cl"));
	compo.add(new Comparators(31, "TL"));
	
	//Collections.sort(compo, (c,cs) -> c.id-cs.id); uper class compocs not required for both 65 and 66 line
	compo.sort((c,cs) -> c.id-cs.id);
	
	for(Comparators cps : compo) {
		System.out.println(cps.id + " "+ cps.name);
	}
	System.out.println("==============================");
	//4.Lambda for Each
	
	compo.forEach(as -> System.out.println(as.id + " =" + as.name));
		
	System.out.println("=====================================");
	
	//5.method reference
	//for print this override toString is important 
	//println(object) internally calls object.toString()
			compo.forEach(System.out::println);	
			
System.out.println("--------------------------------------------");		

System.out.println("====Default & Static Methods====== ");

//for default   1st way
custom cust = new custom() {
	
	public int add(int x, int y) {
		return x + y;
	}
};
System.out.println(cust.add(10, 30));

custom cm = new manual();
System.out.println(cm.jim("hello it working"));

//2nd way
System.out.println(cu.jim("start"));


//static methods
 double mult =custom.multiply(10, 20);
			System.out.println(mult);
	}

}
