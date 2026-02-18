package basicpckg;

public class Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//Arithamatic opretors

	  int a=10;
	  int b=20;
	  System.out.println("a+b="+ (a+b));
	  System.out.println("a-b="+ (a-b)); 
	  System.out.println("a*b="+ (a*b));
	System.out.println("a/b="+ (a/b));//returns quotient
	System.out.println("a%b="+(a&b));//returns reminder
	
	
	//relation opertors
	
	
	int a1=30,b1=25;
	System.out.println(a1>b1);
	System.out.println(a1<b1);
	System.out.println(a1<=b1);
	System.out.println(a1>=b1);
	System.out.println(a1!=b1);
	System.out.println(a1==b1);
	
	
	//assignment operators
	int c=a;
	System.out.println(a+=b);
	System.out.println(a-=b);
	System.out.println(a*=b);
System.out.println(a/=b);




//Logical opretors
//and --a&&b
// or --a!!b
//not--!a

String username="Abc";
String password="Abc123";

System.out.println(username=="Abc"&&password=="Abc123");
System.out.println(username!="Abc");
System.out.println(password!="Abc123");
System.out.println(username!="Abc" ||password =="Abc123");


//unary operators
//++ =incriment by 1,--=decrement by1,pre increment and post decrement




int v3=4;
System.out.println(v3++);//4
System.out.println(++v3);//6
System.out.println(--v3);
//ternary opertors
//varioble name=condition?exp1:exp2
int c1=45,d1=25;
String s1=c1>d1?"c1 is greater":"d1 is greater";
System.out.println(s1);

int A=30,B=20;
int C=0;
System.out.println(C=A);
System.out.println(A);
System.out.println(B=C);
System.out.println(A=B);







//swaping
//qst 1
int A1=40,B1=60;
A1=A1+B1;
B1=A1-B1;
A1=A1-B1;
System.out.println(A1);
System.out.println(B1);






	
	
	
	}

}
