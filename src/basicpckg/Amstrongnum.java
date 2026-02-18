package basicpckg;

import java.util.Scanner;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class Amstrongnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 //int n=153;
		//int rem=0;
		//int sum = 0;
		
		// while(n>0);
		//rem=n%10;
		//rem=sum+rem*rem*rem;
		//n=n/10;
		//}
		// int temp = 0;
		//if (temp =0;
		//{
		//System.out.println("Enter an amstrong number");
		//else
		//{
		//System.out.println("Not an amstrong number");
		//}
		//using scanner
		
  	Scanner sc= new Scanner(System.in);
  	int n,temp,rem;
  	int sum = 0;
  	System.out.println("Enter a number; ");
  	n = sc.nextInt();
  	
  	temp = n;
  	while (temp !=0) {
       rem = temp % 10;
       sum = sum + (rem * rem * rem);
       temp = temp / 10;
  	}
  	if (sum == n)
  	{
  		System.out.println(n + "is an aemstrong number");
  	}
  	else 
  	{ 
  		System.out.println(n + "is not an aemstron g number");
  	}
  	sc.close();
  	}
  			
	}


