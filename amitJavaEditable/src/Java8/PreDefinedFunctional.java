package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

class Store {
	int storeId;

	Store(int storeId) {
		this.storeId = storeId;
	}

	static Integer findLength(String s) {
		return s.length();
	}

}

class Emp {
	int id;
	String name;

	public Emp(int id, String name) {
		this.id = id;
		this.name = name;
	}

}

public class PreDefinedFunctional {

	public static void main(String[] args) {

		System.out.println("=========Predicate(test)========");

		Predicate<String> isLength = s -> s.length() > 0;
		Predicate<String> isLength1 = s -> s.length() < 0;
		Predicate<Integer> isEven = s -> s % 2 == 0;

		System.out.println(isLength.test("Amit"));
		System.out.println(isEven.test(2));
		// NEGATE: reverse the result
		System.out.println(isEven.negate().test(2));
		// AND: both conditions must be true
		System.out.println(isLength.and(isLength1).test("ak"));
		// OR: any one condition true
		System.out.println(isLength.or(isLength1).test("ak"));

		List<Integer> isNumber = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

		for (Integer i : isNumber) {

			if (isEven.test(i)) {
				System.out.println(i);
			}
		}

		System.out.println("=============now implemetion come==========");

		Predicate<Store> passes = s -> s.storeId >= 6;

		Store st = new Store(9);
		Store sto = new Store(4);

		System.out.println(passes.test(st));
		System.out.println(passes.test(new Store(8)));
		System.out.println(passes.test(sto));

		System.out.println("==========Function(apply)===========");
		// Function<T, R> → input → output
		Function<String, Integer> si = s -> s.length();
		System.out.println(si.apply("Amit"));

		Function<Integer, Integer> ii = s -> s * s;
		System.out.println(ii.apply(4));

		Function<Store, String> ss = a -> {
			if (a.storeId > 5)
				return "accecpted";
			else
				return "Not Accepted";
		};
		// we can use ternary
		// a.store>5 ? "accepted" : "not accepted";

		System.out.println(ss.apply(sto));
		System.out.println(ss.apply(st));
		System.out.println(ss.apply(new Store(8)));

		// Method Reference
		Function<String, Integer> sie = Store::findLength;
		System.out.println(sie.apply("amit"));

		System.out.println("========BIFUNCTION======");
		// BiFunction<T, U, R> → (input1, input2) → output
		BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
		System.out.println(add.apply(2, 9));

		BiFunction<String, String, Integer> length = (c, d) -> c.length() + d.length();
		System.out.println(length.apply("amit", "an"));

		Emp p = new Emp(30, "amit");
		BiFunction<Emp, Integer, String> mark = (s1, s2) -> (s1.id + s2 >= 40) ? "pass" : "failed";
		System.out.println(mark.apply(p, 5));

		System.out.println("=========unary operator=======");
		// UnaryOperator<T> → input → same type output
		UnaryOperator<String> upper = s -> s.toUpperCase();
		System.out.println(upper.apply("amit"));

		System.out.println("====BinaryOperator====");
//Takes TWO values of SAME type and returns SAME type result
		BinaryOperator<Integer> mar = (w, q) -> w * q;
		System.out.println(mar.apply(2, 4));

		System.out.println("=====CONSUMER=========");
		// Consumer<T> → takes input, returns NOTHING
		Consumer<String> con = s -> System.out.println(s.toUpperCase());

		con.accept("amit");

		Consumer<Integer> nc = x -> System.out.println(x);
		nc.accept(5);

		Consumer<Emp> cem = s -> {
			System.out.println("id " + s.id);
			System.out.println("name" + s.name);
		};

		Emp e = new Emp(1, "amit");
		Emp e1 = new Emp(2, "ak");

		cem.accept(e);
		cem.accept(e1);

		List<Integer> list = Arrays.asList(10, 20, 30);

		// Consumer
		Consumer<Integer> print = x -> System.out.println(x);

		// forEach internally calls accept()
		list.forEach(print);

		System.out.println("====Supplier=======");
		// Supplier<T> → no input, returns value

		Supplier<String> sup = () -> "hello";
		System.out.println(sup.get());

		Supplier<Integer> sup1 = () -> 100;
		System.out.println(sup1.get());

		Supplier<Integer> randomsupplier = () -> {
			Random r = new Random();
			return r.nextInt(100);
		};
		System.out.println(randomsupplier.get());

		Supplier<Emp> ape = () -> new Emp(4, "ij");
		System.out.println(ape.get().id);
		System.out.println(ape.get().name);
	}

}
