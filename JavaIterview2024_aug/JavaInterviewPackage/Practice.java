package JavaInterviewPackage;

import java.util.Scanner;

public class Practice {

  public static void main(String[] args) {

   Scanner sc= new Scanner(System.in);
   System.out.println("enter the length");
    int n = sc.nextInt();
    int a[] = new int[n];

    for(int i = 0; i<a.length;i++){
      a[i] = sc.nextInt();
    }

    int sum = 0;

    for(int i = 0;i < a.length; i++){
      if(isPrimeNumber(a[i])){
        sum = sum +a[i];
      }
    }
    System.out.println(sum);
    sc.close();
  }

    public static boolean isPrimeNumber(int n){
      int count = 0;
      for(int i = 1; i <= n ; i++){
        if(n % i == 0){
          count++;
        }
      }
      if(count == 2){
        return true;
      }else{
        return false;
      } 
  }
}

