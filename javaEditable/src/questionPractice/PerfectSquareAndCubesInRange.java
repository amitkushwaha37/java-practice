package questionPractice;
//count all the perfect square and perfect cube in a range 1-n ,
//if any number is both square and cube than count as 1
public class PerfectSquareAndCubesInRange {

	public static void main(String[] args) {
		int n = 20;
		int count = 0;
		
		for(int i = 1;i<=n;i++) {
			if(isPerfectSquare(i)) {
				count++;
			}else if(isPerfectCube(i)){
				count++;
			}
	   }
		System.out.println(count);
}
		public static boolean isPerfectSquare(int a) {
			for(int i = 1;i*i<=a;i++) {
				if(i*i==a) {
					return true;
				}
			}
			return false;
		}
	
		public static boolean isPerfectCube(int a) {
			for(int i = 1;i*i*i<=a;i++) {
				if(i*i*i==a) {
					return true;
				}
			}
			return false;
		}
	}


