package Arrays;

import java.util.Arrays;

public class P01_ArraysSyntax {

	public static void main(String[] args) {
		
		/*
		 * 
		a.Array is a continuous block of memory
		b.It is homogeneous  type
		c.it has fixed size
		d.it is non static member
		
		*/
		//    Syntax for writing array
		/*
		1. Using array literal
		
		datatype [] variable = {v1,v2,v3,.....};
		datatype variable [] = {v1,v2,v3,.....};
		*/
		
		String [] name = {"amit","sumit","ak","sk"};
		
		System.out.println(Arrays.toString(name));
//		Array     -	Arrays.toString(array)
//		2D Array	-Arrays.deepToString(array)

		for(int i = 0; i<name.length;i++) {
			System.out.println(name[i]);
		}
		Arrays.stream(name).forEach(System.out::println);
		
		/*2. Using new keyword
		
		datatype[] variable = new datatype [size];
		
		*/
		
		String [] names = new String[4];
		names[0]="amit";
		names[1]="sumit";
		names[2]="ak";
		names[3]="sk";
		System.out.println(Arrays.toString(names));
		
		//3.Lambda
		Arrays.stream(names).forEach(x -> System.out.println(x));
		
	
	}

}
