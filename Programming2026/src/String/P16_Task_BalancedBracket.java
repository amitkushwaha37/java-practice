package String;

import java.util.Stack;

public class P16_Task_BalancedBracket {

	public static void main(String[] args) {
		String s = "{[](){}}";

		anotherWay(s);
		char[] c = s.toCharArray();
		

		Stack<Character> st = new Stack<>();

		for (int i = 0; i < c.length; i++) {
			if (c[i] == '{' || c[i] == '[' || c[i] == '(') {
				st.push(c[i]);
				continue;
			}

			if (st.isEmpty()) {
				System.out.println("Not balanced");
			}

			char pop = st.pop();
			System.out.println(pop);

			switch (pop) {
			case '{':
				if (c[i] != '}') {
					System.out.println("Not balanced");
					return;
				}
				break;
			case '[': if (c[i] != ']') {
				System.out.println("Not balanced");
				return;
			}
			break;
			case '(': if (c[i] != ')') {
				System.out.println("Not balanced");
				return;
			}
			break;
			}
		}

		
		if (st.isEmpty()) {
			System.out.println("balanced");
		} else {
			System.out.println("Not balanced");
		}
	}
	
	public static void anotherWay(String s) {
		
		Stack<Character> st = new Stack<Character>();
		
		for(char ch : s.toCharArray()) {
			
			if(ch == '{') {
				st.push('}');
			}else if(ch == '(') {
				st.push(')');
			}else if(ch == '[') {
				st.push(']');
			}else {
				if(st.isEmpty() || st.pop() != ch) {
					System.out.println("Not balanced");
				}
			}
				
			
		}
		
		System.out.println(st.empty() ? "Balanced" : "Not balanced");
	}

}
