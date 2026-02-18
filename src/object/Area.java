package object;

public class Area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	Area ob1=new Area();
	
	ob1.areaofTriangle();
	
	ob1.areaofCircle(4);
	int a1= ob1.areaofSquare();
	System.out.println("area of square="+ a1);
	int area3=ob1.areaofRectangle(10,5);
	System.out.println("Area of two numbers="+area3);
	}
public void areaofTriangle()


{
	int b=10;
	int h=12;
	double area =0.5*b*h;
	System.out.println("Area of triangle ="+ area);
}
public void areaofCircle(int r)

{
	double area1=3.14*r*r;
	System.out.println("Area of circle="+area1);
	
	
}
public int areaofSquare()
{
	int a1=2;
	
	int area2=a1*a1;
	
	return area2;
}


public int areaofRectangle(int i,int b )
{
	int area3=1*b;
	return area3;
	
}}

