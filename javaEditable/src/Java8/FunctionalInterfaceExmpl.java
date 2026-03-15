package Java8;

//@FunctionalInterface
//interface Msg{
//	String message(String msg);
//}
//
//public class FunctionalInterfaceExmpl {
//	public static void main(String[] args) {
//		
//		Msg msg = (text) -> text;
//		System.out.println(msg.message("Sumit Ksuwhaa"));
//	}
//}


//1: Functional Interface for Addition

//@FunctionalInterface
//interface Adder{
//	int add(int a, int b);
//			
//}
//
//public class FunctionalInterfaceExmpl{
//	public static void main(String[] args) {
//		
//		Adder adder = (a, b) -> a+b;
//		System.out.println(adder.add(1, 2));
//	}
//}

//2: Functional Interface for String Manipulation

//@FunctionalInterface
//interface StringFormatter{
//	String format(String str);
//}
//public class FunctionalInterfaceExmpl{
//	public static void main(String[] args) {
//		StringFormatter formatter = (str) -> str.toUpperCase();
//		System.out.println(formatter.format("sumit"));
//	}
//	
//}

//3: Functional Interface for Number Checker

//@FunctionalInterface
//interface NumberChecker{
//	boolean check(int n);
//}
//
//public class FunctionalInterfaceExmpl{
//	public static void main(String[] args) {
//		NumberChecker checker = (n) -> n % 2 == 0;
//		System.out.println(checker.check(10));
//	}
//}

//4: Functional Interface with Default Method

//@FunctionalInterface
//interface Printer{
//	void print(String msg);
//	
//	default void name() {
//		System.out.println("sumit Kushwaha");
//	}
//}
//
//public class FunctionalInterfaceExmpl{
//	public static void main(String[] args) {
//		Printer printer = (msg) -> System.out.println(msg);;
//		printer.print("I am Sumit");
//		printer.name();
//		
//	}
//}


