package BinaryQuestions;

public class P06_BinarytohexaDecimal {

	public static void main(String[] args) {
		//binary to decimal
		int n = 1100;
		int dec=0;
		int k=1;
		
		while(n != 0) {
			int dig = n % 10;
			dec = dec + dig * k;
			n = n/10;
			k=k*2;
		}
		System.out.println(dec);

		//decimal to hexadecimal
		int hexDec=dec;
		String rem = "";
		
		while(hexDec != 0) {
			int digs = hexDec % 16;
			if(digs ==10) {
				rem = "a" + rem;
			}else if(digs == 11) {
				rem = "b" + rem;
			}else if(digs == 12) {
				rem = "c" + rem;
			}else if(digs == 13) {
				rem = "d" + rem;
			}else if(digs == 14) {
				rem = "e" + rem;
			}else if(digs == 15) {
				rem = "f" + rem;
			}else if(digs == 16) {
				rem = "g" + rem;
			}else {
				rem = digs + rem;
			}
			hexDec= hexDec / 16;
		}
		System.out.println(rem);
	}

}
