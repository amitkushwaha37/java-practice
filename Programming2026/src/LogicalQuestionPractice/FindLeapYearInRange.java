package LogicalQuestionPractice;

public class FindLeapYearInRange {

	public static void main(String[] args) {
		
		//int year= 2024;
		
		for (int i = 1600; i <=3000; i++) {
			
			if(i % 400==0 || (i % 4==0 && i %100 !=0 )) {
				System.out.println("leap" + i);
			}
//			else {
//				System.out.println("not leap");
//			}
		}
		

	}

}
