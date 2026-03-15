package String;

public class P22_Task_Count_HI_InGivenString {

	public static void main(String[] args) {
		
		String s = "xxxx3hihihiiuiuhihihixx";
		//1st way
		int county = counthi(s);
		System.out.println(county);
		int count=0;
		int counti=0;
		//2nd way
		for (int i = 0; i < s.length()-1; i++) {
			if(s.charAt(i) =='h' && s.charAt(i+1)=='i') {
				counti++;
			}
		}
		//3rd way
		while(s.contains("hi")) {
			count++;
		s=	s.substring(s.indexOf("hi")+2 );
		}
		
		System.out.println(count);
		System.out.println(counti);
	}

	private static int counthi(String s) {
		
		if(s.contains("hi")) {
			return 1 + counthi(s.substring(s.indexOf("hi") + 2));
		}
		return 0;
	}

}
