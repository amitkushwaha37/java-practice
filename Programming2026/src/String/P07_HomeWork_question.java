package String;

//input = MU1M2B34AI
//output = 6MUMBAI10

public class P07_HomeWork_question {

	public static void main(String[] args) {
		String s = "MU1M2B34AI";

		String rev ="";
		int sum=0;
		String add="";
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i)>='A' && s.charAt(i) <= 'Z' ) {
				rev = rev+ s.charAt(i);
			}
			if(s.charAt(i) >= '0' && s.charAt(i) <= '9') {
				int j= s.charAt(i) - '0';
				sum = sum + j;
			}
		}
		add=rev.length() + rev+ sum;
		System.out.println(add);
		
	}

}
