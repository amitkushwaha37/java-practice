package questionPractice;

//swapping 2 number using 3rd number

public class SwappingNumber {

	public static void main(String[] args) {
		int a = 3,b=7;	
		System.out.println("Before Swapping");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		
		int c = a;
		a = b;
		b = c;
		
		System.out.println("After Swapping");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
	}

}
