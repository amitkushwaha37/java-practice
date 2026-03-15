package javaEditable;

import java.util.Scanner;

public class alpha {

    public static void main(String[] args) {

      Scanner sc =new Scanner(System.in);
	  char ch= sc.next().charAt(0);
	  whatChar(ch);
    }
    
      public static void whatChar(char ch) {

	      if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z')){
	    	  System.out.println("its an Alphabat");
	    	  
	    	  if((ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u') || 
	    	  (ch=='A'|| ch=='E'|| ch=='I'|| ch=='O'|| ch=='U')){
	    		  System.out.println("its an vowel");
	    	  }else {
	    		  System.out.println("its an consonant");
	    	  }
	      }else if(ch>='0' && ch<'9') {
	    	  System.out.println("its Number");
	      }else {
	    	  System.out.println("its an special character");
	      }
   }
}