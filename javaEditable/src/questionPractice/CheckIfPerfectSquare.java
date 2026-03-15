package questionPractice;

//find a perfect square of the number
public class CheckIfPerfectSquare {

	public static void main(String[] args) {
		int n = 23;
		boolean isPerfectSquare = false;
		
		for(int i = 1;i*i<=n;i++) {
			if(i*i == n) {
				isPerfectSquare = true;
			}
		}
		if(isPerfectSquare) {
			System.out.println(n + " number is perfet square");
		} else {
			System.out.println(n + " number is not a perfect square");
		}
	}

}
