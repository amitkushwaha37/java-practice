package Arrays;

public class P09_3rdSmallestNumberInArray {

	public static void main(String[] args) {
		int a[] = {1,3,5,7,9,10,51,0};
		int small = Integer.MAX_VALUE;
		int ssmall = Integer.MAX_VALUE;
		int tsmall = Integer.MAX_VALUE;
		
		for(int i = 0;i<a.length;i++) {
			if(a[i] < small) {
				tsmall = ssmall;
				ssmall = small;
				small = a[i];
			}else if(a[i] < ssmall && a[i] != small) {
				ssmall = a[i];
			}else if(a[i] < tsmall && a[i] != ssmall && a[i] != tsmall) {
				tsmall = a[i];
			}
		}
		System.out.println(small);
		System.out.println(ssmall);
		System.out.println(tsmall);
	}

}
