package questionPractice;

//swapping number without using 3rd variable 
public class SwappingNumbWithout3rdVar {

	public static void main(String[] args) {
		int a = 4,b=2;
		System.out.println("Before Swapping");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		
		a = a+b;
		b = a-b;
		a = a-b;
		
		/*
		 * a = a*b; a = 4*2;  =8
		 * b = a/b; b = 8/2;  =4
		 * a = a/b; a = 8/4;  =2
		 */
		
		System.out.println("After Swapping");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
	}

}
