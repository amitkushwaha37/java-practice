package StringStringBuffer;

public class P01_Intro {

	public static void main(String[] args) {
		String s = "Jdpiders";
		s.concat("thane");//immutable
		System.out.println(s);
		
		StringBuffer sb = new StringBuffer("Qspiders");
		sb.append(" Thane");//mutable
		System.out.println(sb);
		
	}
}
