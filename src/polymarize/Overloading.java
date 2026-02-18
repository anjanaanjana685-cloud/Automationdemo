package polymarize;

import oopsConcepts.Accessmodifier;

public class Overloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Overloading ob=new Overloading();
		
		
          ob.add();
          ob.add(10, 20);
          ob.add(10, 20);
          
	}
public void add()

{ 
	int a=10;
	int b=20;
	int sum=a+b;
	System.out.println(sum);
	

}

	public void add(int a,int b)
	{
		int sum=a+b;
		System.out.println(sum);
	}
	public void add(double a,int b)
	{
		double sum=a+b;
		
		System.out.println(sum);
	}
	
	
}

