package String;

public class P19_CheckIfStringIsRotatedOrNot {

	public static void main(String[] args) {
	
		String s1 = "xyz";
		String s2 = "yzx";
		
		String s3 = s1 + s1;
		System.out.println(s3);
		if(s3.contains(s2)) {
			System.out.println("rotated");
		}else {
			System.out.println("Not rotated");
		}

	}

}
