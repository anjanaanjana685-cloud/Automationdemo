package object;

public class Employee {

	int empId;
	
	String empName;
	
	int salary;
	
	 String empDesg;
	 
	 
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee ob1=new Employee();
		ob1.empId=101;
		ob1.empName="Abc";
		ob1.empDesg="Test Engineer";
		
		ob1.empDetales();
		
		Employee ob2=new Employee();
		ob2.empId=102;
		ob2.empName="Def";
		ob2.empDesg="Dev";
		
		ob2.empDetales();
		
		Employee ob3=new Employee();
		ob3.empId=104;
		ob3.empName="Ghi";
		ob3.empDesg="Hr";
		
		ob3.empDetales();
		
		

		
	}
	public void empDetales()
	{
		System.out.println(empId);
		System.out.println(empName);
		System.out.println(empDesg);
	}

		
		
		
		
		
		
		
		
		
		
		
	}

