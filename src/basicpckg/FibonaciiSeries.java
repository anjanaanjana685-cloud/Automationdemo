package basicpckg;

import java.util.Scanner;

public class FibonaciiSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter number of terms: ");
    
      int n=sc.nextInt();
      int a = 0, b = 1;
      for (int i = 1; i <= n; i ++) {
    	  System.out.print(a + " ");
    	  int c = a + b ;
    	  a=b;
    	  b=c;
      }
      
	}

}
