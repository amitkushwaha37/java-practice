package oops.Interface;


abstract class Example11 {							//>javac Example11.java
	abstract void m1();								//>java Example11

	static int a = m2();
	static int m2(){
		System.out.println("Ex class SV");
		return 50;
	}
	static{
		System.out.println("Ex class SB");
	}
	static void m3(){
		System.out.println("Ex class SM");
	}
	public static void main(String[] args){
		System.out.println("Ex class MM");
		System.out.println(a);
		m3();
		//Example11 e1 = new Example11();
	}

	int x = m4();
	int m4(){
		System.out.println("Ex class NSV");
		return 60;
	}

	{
		System.out.println("Ex class NSB");
	}

	Example11() {
		System.out.println("Ex class NPC");
	}

	void m5(){
		System.out.println("Ex class NSM");
	}
}

class Sample11 extends Example11{
	void m1(){
		System.out.println("m1 is executed from Sample11");
	}
}

class Test05 {										//>javac Test05.java
	public static void main(String[] args){			//>java Test05
		Example11 e1 = new Sample11();
		e1.m1();
		e1.m3();
		e1.m5();
	}
};