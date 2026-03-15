package LogicalQuestionPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class emp implements Comparable<emp>{
	int id;
	String name;
	
	public emp(int id, String name) {
		
		this.id = id;
		this.name = name;
	}
	
	@Override
	public int compareTo(emp e) {
		//return this.id - e.id; 
		 return Integer.compare(this.id, e.id);
	}
	
}


public class Sorting {

	public static void main(String[] args) {
		
		List<Integer> score= Arrays.asList(8,1,1,3,4,5,67);
		
		//Collections.sort(score);
		Collections.sort(score, (a,b) -> b-a);
		System.out.println(score);
		
		List<emp> l = new ArrayList<emp>();
		emp e = new emp(3, "ak");
		emp e1 = new emp(8, "ay");
		l.add(e);
		l.add(e1);
		Collections.sort(l,(a,b) -> b.id-a.id);
		for (emp emp : l) {
			System.out.println(emp.id +" = "+ emp.name);
		}
		
		System.out.println("===========");
		
		Collections.sort(l,(a,c)-> a.name.compareTo(c.name));
		for (emp emp : l) {
			System.out.println(emp.id +" = "+ emp.name);
		}
	}

}
