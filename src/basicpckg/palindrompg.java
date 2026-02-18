package basicpckg;

import java.util.Scanner;

public class palindrompg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter a number:");
		int num =sc.nextInt();
		
		int original = num, rev = 0;
		while (num !=0) {
			rev = rev *10 + num % 10;
			num /=10;
			
		}
		if (original == rev)
			  System.out.println("Palindrom number");
		else
			System.out.println("Not a palindrom");
		
	}

}
