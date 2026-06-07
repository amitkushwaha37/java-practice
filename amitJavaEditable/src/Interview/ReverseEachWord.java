package Interview;

import java.util.Arrays;
import java.util.stream.Collectors;


public class ReverseEachWord {

	public static void main(String[] args) {
		
		//5.Reverse Each word in Sentence
		
		String revSenten="java is good Java is bad JAva is awesome";  
		
		
		//only word reverse
		String sd1=Arrays.stream(revSenten.split(" ")).map(s -> new StringBuilder(s).reverse().toString()).collect(Collectors.joining(" "));
	       System.out.println(sd1);
		
		
		//reverse ka reverse
	String sd=Arrays.stream(revSenten.split(" ")).map(s -> new StringBuilder(s).reverse().toString()).reduce((a,d) -> d + " "+ a).orElse(" ");
       System.out.println(sd);
	}

}
