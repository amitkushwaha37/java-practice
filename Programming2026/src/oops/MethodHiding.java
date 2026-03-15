package oops;


class tree{
         int i =10;
	public static void branch() {
		System.out.println("super");
	}
}
class root extends tree{
	int i=20;
	
	public static void branch() {
		System.out.println("sub");
	}
}


public class MethodHiding {

	public static void main(String[] args) {
		tree t = new tree();
		t.branch();
		System.out.println(t.i);
		
		root r = new root();
		r.branch();
		System.out.println(r.i);
		
		tree tr = new root();
		tr.branch();
		System.out.println(tr.i);
		
		root rt = (root)tr;
		rt.branch();
		System.out.println(rt.i);

	}

}
