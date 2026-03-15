package questionPractice;

//create a list and sort the score in descending order if it has same value 
//than sort in the basis of name

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class player implements Comparable<player>{
	String name;
	int score;
	
	player(String name,int score){
		this.name=name;
		this.score=score;
	}
	
	@Override
	public int compareTo(player o) {
		if (this.score == o.score) {
            return this.name.compareTo(o.name);
        } else {
            return Integer.compare(o.score, this.score);
        }
		
	}
}
public class sorting {

	public static void main(String[] args) {
		List a = new ArrayList();
		
		player p1 = new player("sumit",400);
		player p2 = new player("raj",200);
		player p3 = new player("amit",400);
		
		a.add(p1);
		a.add(p2);
		a.add(p3);
		
		Collections.sort(a);
		
		for(Object o : a) {
			player p = (player)o;
		System.out.println(p.name +" "+ p.score);
		}
	}

}
