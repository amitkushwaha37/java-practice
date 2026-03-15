package String;
//length < 8
//contains atleast 1 uppercase
//contains atleast 1 lowercase
//contains atleast 1 numeric value
//contains atleast 1 special character
//does not contain space
import java.util.Scanner;

public class P29_Password_is_StrongOrNot {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Password");
		String s= sc.nextLine();
		
		boolean upperCase = false;
		boolean  lowerCase = false;
		boolean  num = false;
		boolean special = false;
		
		char [] ch = s.toCharArray();
		
		for (int i = 0; i < ch.length; i++) {
			if(ch[i] >= 'A' && ch[i] <= 'Z') {
				upperCase = true;
			}else if(ch[i] >= 'a' && ch[i] <= 'z') {
				lowerCase = true;
			}else if(ch[i] >= '0' && ch[i] <= '9') {
				num = true;
			}else {
				special = true;
			}
		}
		
		if(s.length() >=8 && upperCase && lowerCase && num && special && !s.contains(" ")) {
			System.out.println("Strong Password");
		}else {
			System.out.println("Weak Password");
		}
		}
		

	
}
