package String;
//check if the Second is the rotation of the first string

public class P19_CheckIfStringIsRotatedOrNot {

	public static void main(String[] args) {
		String s1 = "xyz";
		String s2 = "yzx";
		
		String s3 =s1 + s1;
		System.out.println(s3);
		if(s3.contains(s2)) {
			System.out.println("Rotation");
		}else {
			System.out.println("not a rotaion");
		}		        
	}
}


//this is correct code by the way and i did not change it because i am not sure
//if (s1.length() != s2.length()) {
//    System.out.println("Not a rotation");
//    return;
//}
//
//String s3 = s1 + s1; // Correct concatenation
//if (s3.contains(s2)) {
//    System.out.println("Rotation");
//} else {
//    System.out.println("Not a rotation");
//}

