package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

////Leader in Array kya hota hai?
//
//Array ka wo element jo apne RIGHT side ke sab elements se BADA ho
//
//👉 Last element hamesha leader hota hai (kyunki uske right me kuch hota hi nahi)
public class P18_FindTheLeaderInArray {

	public static void main(String[] args) {
		
		int a[] = {8,7,4,3,5,2};   //8 is greater than right side ,7 also  ,4 is not beacuse of 5 , 3 not, 5 yes and 2 also;
		
		System.out.println(Leader(a));
		
		for (int i = 0; i < a.length; i++) {
			boolean Leader = true;
			for (int j = i+1; j < a.length; j++) {
				if(a[i]<a[j]) {
					Leader=false;
					
				}
			}
			if(Leader) {
				System.out.print(a[i] + " ");
			}
		}
	}

	private static List<Integer> Leader(int[] a) {
		
		if(a ==null || a.length==0) {
			return new ArrayList<Integer>();
		}
		
		List<Integer> lead = new ArrayList<Integer>();
		
		int maxLead = a[a.length-1];
		
		lead.add(maxLead);
		
		for (int i = a.length-2; i >= 0; i--) {
			
			if(a[i] >= maxLead) {
				
				maxLead =a[i];
				lead.add(a[i]);
			}
		}
		
		Collections.reverse(lead);
		
		return lead;
	}

}
