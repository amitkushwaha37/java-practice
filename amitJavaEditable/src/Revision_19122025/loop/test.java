package Revision_19122025.loop;

import java.util.Arrays;
import java.util.Stack;

public class test {

	public static void main(String[] args) {
		
		String s = "{()[]}";

		char[] c = s.toCharArray();

		Stack<Character> st = new Stack<>();

		for (int i = 0; i < c.length; i++) {

			if (c[i] == '{' || c[i] == '(' || c[i] == '[') {
				st.push(c[i]);
				continue;
			}
			
			if (st.isEmpty()) {
				System.out.println("Balance");
				return;
			}
			// System.out.println("============");
			// System.out.println(st.lastIndexOf(c[i]));
			char pop = st.pop();
			System.out.println(pop);
			switch(pop){
				case '{': if(c[i]==']' || c[i]==')') {
					System.out.println("not balance");
					return;
				}
				break;
				case '(': if(c[i]=='}' || c[i]==']') {
					System.out.println("not balance");
					return;
				}
				break;
				case '[': if(c[i]=='}' || c[i]==')') {
					System.out.println("not balance");
					return;
				}
				break;
			}
		}

//		System.out.println(st);
//		if() {
//			
//		}
		
		if(st.isEmpty()) {
			System.out.println("Balalnce");
		} else {
			System.out.println("is not blanace");
		}
	}

}
