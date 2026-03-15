package Revision_19122025.loop;

import java.util.Arrays;
import java.util.List;

public class test2 {

	
	public static void main(String[] args) {
		
		List<Integer> square = Arrays.asList(1,2,3,4,56,6);
		square.stream().map(n -> n * n).forEach(n -> System.out.println(n));
	}
}
