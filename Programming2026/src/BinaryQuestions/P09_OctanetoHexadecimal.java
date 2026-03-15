package BinaryQuestions;

public class P09_OctanetoHexadecimal {

	public static void main(String[] args) {
		
		// octane to decimal
		int n = 14;
		int sum = 0;
		int x = 1;
		
		while(n != 0) {
			int digit = n % 10;
			sum = sum + digit * x;
			n = n/10;
			x=x*8;
		}
		System.out.println(sum);
		// decimal to hexadecimal
		decimaTOHexadecimal(sum);
		
	}
	public static void decimaTOHexadecimal(int n) {
		
		String hex = "";
		
		while(n != 0) {
			
			int rem = n%16;
			
			if(rem ==10) {
				hex = "a" + hex;
			}else if(rem ==11) {
				hex = "b" + hex;
			}else if(rem ==12) {
				hex = "c" + hex;
			}else if(rem ==13) {
				hex = "d" + hex;
			}else if(rem ==14) {
				hex = "e" + hex;
			}else if(rem ==15) {
				hex = "f" + hex;
			}else if(rem ==16) {
				hex = "g" + hex;
			}else {
				hex = rem+ hex;
			}
			n = n/16;
			
			
		}
		System.out.println(hex);

	}

}
