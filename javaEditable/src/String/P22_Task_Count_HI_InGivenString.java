package String;

public class P22_Task_Count_HI_InGivenString {

	public static void main(String[] args) {
		String s = "xxxx3hihihiiuiuhihihixx";
		int count = countHi(s);
		
		System.out.println(count);
	}
	public static int countHi(String s) {
		
		if(s.contains("hi")) {
			return 1 + countHi(s.substring(s.indexOf("hi") + 2));
		}
		return 0;	
	}
		
}

