package BinaryQuestion;

public class OctalToHexaDecimal {

	public static void main(String[] args) {
		int n = decimal(14);
		
		String hexa = "";
		
		while(n != 0) {
			int rem = n % 16;
			if(rem == 10) {
				hexa = "a" + hexa;
			}else if(rem == 11) {
				hexa = "b" + hexa;
			}else if(rem == 12) {
				hexa = "c" + hexa;
			}else if(rem == 13) {
				hexa = "d" + hexa;
			}else if(rem == 14) {
				hexa = "e" + hexa;
			}else if(rem == 15) {
				hexa = "f" + hexa;
			}else {
				hexa = rem + hexa;
			}
			
			n = n/16;
		}
		System.out.println(hexa);
	}
		
		public static int decimal(int n) {
		
			int sum = 0;
			int x = 1;
			
			while(n != 0) {
			int digit = n % 10;
			sum = sum + digit * x;
			n = n/10;
			x = x*8;
		}
		return sum;
	}
}