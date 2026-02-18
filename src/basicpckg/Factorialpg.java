package basicpckg;

import java.util.Scanner;

public class Factorialpg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number:");
		int n =sc.nextInt();
	
		int f =1;
		for (int i =1;i<=n;i++)
		{
			f=f*i;
		}
		System.out.println("factorial="+f);
		}
		

	}


