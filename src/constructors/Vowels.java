package constructors;

import java.util.Scanner;


public class Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);

System.out.println("Enter a string :");

String s=sc.next();

Vowels ob=new Vowels();

int vwlcnt=ob.vowelCount(s);

System.out.println("Vowel count in entered string="+vwlcnt);	
	}
 public int vowelCount(String s)
 {
 
int count=0;
for(int i =0;i<s.length();i++)
	
{
	
char c=s.charAt(i);
if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
{
	count++;
}
}return count;
}
}
