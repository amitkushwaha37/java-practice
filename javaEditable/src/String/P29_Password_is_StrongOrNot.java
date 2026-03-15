package String;

import java.util.Scanner;

//length < 8
//contains atleast 1 uppercase
//contains atleast 1 lowercase
//contains atleast 1 numeric value
//contains atleast 1 special character
//does not contain space


public class P29_Password_is_StrongOrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter password");
		String s = sc.nextLine();
		
		boolean isUpper = false, isLower = false, isNumber = false, isSpecial = false;

		for(char ch : s.toCharArray()) {
			if(ch >= 'A' && ch <= 'Z') {
				isUpper = true;
			}else if(ch >= 'a' && ch <= 'z') {
				isLower = true;
			}else if(ch >= '0' && ch <= '9') {
				isNumber = true;
			}else {
				isSpecial = true;
			}
		}
		if(s.length()>=8 && isUpper && isLower && isNumber && isSpecial && !s.contains(" ")) {
			System.out.println("Strong Password");
		}else {
			System.out.println("Weak Password");
		}
	}
}