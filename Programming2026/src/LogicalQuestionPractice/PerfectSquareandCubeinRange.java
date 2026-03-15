package LogicalQuestionPractice;

public class PerfectSquareandCubeinRange {

	public static void main(String[] args) {
		
		int scount=0;
		int qcount=0;
		int unique=0;
		for(int i =1; i<=20; i++) {
			 boolean isSquare = false;
	            boolean isCube = false;
			for(int j =1; j<=i; j++) {
				if(j * j == i) {
					System.out.println("square =" + i);
					scount++;
					isSquare=true;
				}
				if(j*j*j ==i) {
					System.out.println("cube =" + i);
				qcount++;
				isCube=true;
				}
			}
			
			if(isSquare || isCube) {
				unique++;
			}
		
		}
		
		
		System.out.println(unique);
		//System.out.println(qcount);

	}

}
