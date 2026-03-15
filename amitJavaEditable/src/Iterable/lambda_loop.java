package Iterable;

import java.util.ArrayList;
import java.util.List;

public class lambda_loop {

	public static void main(String[] args) {

		List<String> list = new ArrayList<String>();
		list.add("amit");
		list.add("sumit");
		
		list.forEach(element -> {System.out.println(element);});
	
		
	}

}
