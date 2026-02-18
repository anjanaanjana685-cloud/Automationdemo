package basicpckg;

import java.util.Scanner;

public class Primenumpg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
     Scanner SC = new Scanner(System.in);
     int n = SC.nextInt();
     
     boolean prime = true;
     if (n <=1)
    	 prime = false;
     
     for (int i = 2; i <=n / 2; i++) {
    	 if (n % i == 0) {
    	 prime = false;
        break;
	}
     }

  if (prime)
	  System.out.println("Prime Number");
  else
	  
    System.out.println(" Not a Prime Number");
 
    }

}
