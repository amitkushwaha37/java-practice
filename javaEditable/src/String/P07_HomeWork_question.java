package String;

//input = MU1M2B34AI
//output = 6MUMBAI10

public class P07_HomeWork_question {

	public static void main(String[] args) {
		String s = "MU1M2B34AI";
		String res = "";
		
		String alpha = "";
		int sum = 0;
		
		for (int i = 0; i < s.length(); i++) {
			//checking the alphabets is present in the String
			if(s.charAt(i) >= 'A' && s.charAt(i)<= 'Z') {
				alpha = alpha + s.charAt(i);
			}
			//checking the number is present integer the String
			if(s.charAt(i) >= '0' && s.charAt(i)<= '9') {
				//ASCII value of (i) - ASCII value of '0'; --- ASCII '0'=48....... 
				int j = s.charAt(i) - '0' ;
				sum = sum + j;
			}
		}
		res = alpha.length() + alpha + sum;
		System.out.println(res);
	}

}
