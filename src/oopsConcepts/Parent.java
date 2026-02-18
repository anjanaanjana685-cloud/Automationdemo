package oopsConcepts;

public class Parent {
	int age;
	public void parentDetales()
	{
		System.out.println("Parent properties");
		
	}

class child extends Parent {
	public void childMethod()
	{
		System.out.println("Child properties");
		
		
	}
	
	public class SingleLevelInherience{
}
	
		public static void main(String[] args) {
	}
		// TODO Auto-generated method stub
		
		
child ob=new child ();
ob.childMethod();
ob.parentDetales();
	}
