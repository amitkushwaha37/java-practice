package Arrays;

public class P21_BubbleSort_Name {

	public static void main(String[] args) {
		
		char[]a= {'a','g','q','u','d'};
			for (int i = 0; i < a.length; i++) {
				for (int j = i+1; j < a.length; j++) {
					if(a[i]>a[j]) {
						char temp=a[i];
						a[i]=a[j];
						a[j]=temp;
					}
				}
			}
			for (int j = 0; j < a.length; j++) {
				System.out.print(a[j] + " ");
			}
	}

}
