package Java8;

import java.util.Arrays;
import java.util.List;

@FunctionalInterface
interface Haki {

	void msg(String msg);

}

class Test {

	static void jok(String s) {
		System.out.println(s);
	}

	void print(String st) {
		System.out.println(st);
	}

	// constructor that matches Functional Interface method
	Test(String msg) {
		// constructor logic
		System.out.println("Constructor called with msg = " + msg);
	}

}

public class Method_Constructor_Reference {

	public static void main(String[] args) {

		List<String> ls = Arrays.asList("A", "B", "C");

		ls.forEach(x -> Test.jok(x));
		System.out.println("---------------");
		ls.forEach(Test::jok);
		System.out.println("==============");
		ls.forEach(a -> System.out.println(a));
		System.out.println("===============");
		ls.forEach(System.out::println);

		System.out.println("====now implemet interface=====");

		Haki h = (msg) -> Test.jok(msg);
		h.msg("started");

		Haki ha = Test::jok;
		ha.msg("Testing");

		System.out.println("====now class instance wala=========");

		Test t = new Test("hello");

		Haki hk = (msg) -> t.print(msg);
		
		hk.msg("instance type");

		Haki hi = t::print;
		hi.msg("insteance :: wala");

		System.out.println("========================");

		Haki hks = (msg) -> new Test(msg);
		hks.msg("Constructor working");

		Haki hki = Test::new;
		hki.msg("constructor msg refernce worked");

	}

}
