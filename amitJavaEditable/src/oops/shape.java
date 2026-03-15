package oops;

class allShape{
	
	void findArea() {
		System.out.println("all area formula");
	}
	
}

class Rectangle extends allShape{
	
	private int length;
	private int breadth;
	
	Rectangle(int length, int breadth){
		this.length=length;
		this.breadth= breadth;
	}
	
	void findArea() {
		int Area = length * breadth;
		System.out.println("area recrangle=" + Area);
		
	}
}

class triangle extends allShape{
	
	private double breadth;
	private double height;
	
	public triangle(double breadth,double height) {
		this.breadth= breadth;
		this.height= height;
	}
	
	void  findArea(){
		double area = 6 * breadth * height;
		System.out.println("triangle="+ area);
		
	}
	
	
}

public class shape {

	public static void main(String[] args) {

		allShape s = new Rectangle(2, 3);
		s.findArea();
		allShape s1 = new triangle(7.5,8.8);
		s1.findArea();
		
	}

}
