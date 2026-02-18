package string;

import java.util.Scanner;

public class Reverspg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string :");
		String s=sc.next(); 
		String rev=" ";
		 
		//Hello olleh
		
		for (int i =s.length()-1;i>=0;i--)
		{
			rev =rev+s.charAt(i);
			
		}
		System.out.println("Reversed string"+rev);
	
	}

}
