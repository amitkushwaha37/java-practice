package questionPractice;

public class ProductOfAllEvenNumber {

	public static void main(String[] args) {
		int n = 1,product=1;
		for(int i =10;i>=n;i--) {
			if(i % 2==0) {		
				product = product*i;
			}
		}
		System.out.println(product);
	}

}
