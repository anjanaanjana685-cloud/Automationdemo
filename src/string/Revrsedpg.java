package string;

import java.util.Scanner;
import java.util.sacnner;


public class Revrsedpg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a string :");
		
		String s=sc.nextLine(); 
		String [] words=s.split(" ");
		String rev=" ";
		
		for (int i=words.length-1;i>=0;i--);
		
		{
			rev=rev+ words[i]+" ";
			
		}
		System.out.println("Reversed String ="" +rev);"
				
	}
	

}
