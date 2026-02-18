package basicpckg;

import java.util.Scanner;

public class Checkalphabet {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	

		Scanner SC=new Scanner (System.in);
		  System.out.print("Enter a character:");
       char ch = SC.next().charAt(0);
       
       if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'Z'))
    	   
    	   System.out.println("It is an alphabet");
       
       else
    	   System.out.println("Not an alphabet");
	}
	
	
	}


