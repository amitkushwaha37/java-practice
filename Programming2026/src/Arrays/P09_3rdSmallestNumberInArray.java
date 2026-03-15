package Arrays;

public class P09_3rdSmallestNumberInArray {

	public static void main(String[] args) {
	
		int a[] = {4, 2, 3, 5, 7, 1, 0};
		
		int small1=Integer.MAX_VALUE;
		int small2=Integer.MAX_VALUE;
		int small3=Integer.MAX_VALUE;
		
		for (int i = 0; i < a.length; i++) {
			
			if(a[i]<small1) {
				
				small3=small2;
				small2=small1;
				small1=a[i];
			}else if(a[i] < small2 && a[i] != small1){
				     small3 =small2;
				     small2=a[i];
				    		 
			}
			
			else if(a[i] <small3 && a[i] != small2 && a[i] != small1) {
				small3=a[i];
			}
		}
		System.out.println(small3);
	}

}
