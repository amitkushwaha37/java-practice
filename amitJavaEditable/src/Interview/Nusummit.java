package Interview;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Nusummit {

	public static void main(String[] args) {

		String s = "java full stack developer";

		StringBuilder h = new StringBuilder();

		for (String sa : s.split(" ")) {

			h.append(sa.substring(0, 1).toUpperCase());

			h.append(sa.substring(1, sa.length()) + " ");

		}

		System.out.println(h);
		
		
		//using stream
		
	String capFirst=	Arrays.stream(s.split(" ")).map(d -> d.substring(0, 1).toUpperCase() + d.substring(1)).collect(Collectors.joining(" "));

	System.out.println(capFirst);
	}
}
