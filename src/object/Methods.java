package object;

public class Methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Methods ob1= new Methods();
		ob1.add();
		ob1.sub(10, 30);
		ob1.sub(50, 10);
	int m=	ob1.mul();
	System.out.println("mul= "+m);
	int d=ob1.div(a,b);
		System.out.println("div= "+d);
	}

	 public void add()
	 {
		 int a=10;
		 int b=20;
		 int sum=a+b;
		 System.out.println("add = "+sum);
		 
	 }
	 public void sub(int a,int b)
	 {
		 int c=a-b;
		 System.out.println("sub ="+c);
	 }
	 public int mul()
	 {
		 int a = 10;
		 int b = 20;
		 int c = a*b;
		 return c;
		 
	 }
	 public double div(double a, double b)
	 {
		 double c=a/b;
		 return c;
		 
		 
	 }
	 }
}

