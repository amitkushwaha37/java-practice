package InterviewQuestion;

import java.util.Iterator;

public class HarshadNumberOrNivenNumber {
  //number divisible by sum of the digit   
	public static void main(String[] args) {
		
		int[] a = {1,2,3,4};
		
		int num=0;
		for(int i :a) {
			num = num * 10 + i;
		}
		System.out.println(num);
		 int temp=num;
		 int sum=0;
		 while(temp != 0) {
			 int digit = temp % 10;
			 sum = sum + digit;
			 temp=temp/10;
		 }
		 if(temp % sum==0) {
			 System.out.println("niven");
		 }else {
			 System.out.println("not a niven number");
		 }
		
	}

}
