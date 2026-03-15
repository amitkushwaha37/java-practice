package String;

import java.util.Stack;

public class P16_Task_BalancedBracket {

	public static void main(String[] args) {
		String s = "([{])}{[]}";
		
		char [] ch = s.toCharArray();
//		System.out.println(Arrays.toString(ch));
		
		Stack<Character> stack = new Stack<>();
		
		for (int i = 0; i < ch.length; i++) {
			if(ch[i] == '(' ||ch[i] == '[' ||ch[i] == '{') {
				stack.push(ch[i]); //(
				continue;
			}
			if(stack.isEmpty()) {
				System.out.println("Is not balanced");
				return;
			}
			System.out.println("stack ="+ stack);
			char pop = stack.pop();    // {
			System.out.println("pop =" + pop);
			
			switch(pop) {
			case '{':
				if(ch[i] == ']' || ch[i] == ')') {  // ch5= }
					System.out.println("is not balanced");
					return;
				}
				break;
			case '[':
				if(ch[i] == '}' || ch[i] == ')') {
					System.out.println("Is not balanced");
					return;
				}
				break;
			case '(':
				if(ch[i] == ']' || ch[i] == '}') {
					System.out.println("Is not balanced");
					return;
				}
			}
		}
		if(stack.isEmpty()) {
			System.out.println("Balanced");
		}else {
			System.out.println("Is not balanced");
		}
	}
}
