package constructors;

public class Employee {
	
	int empId;
	String emName;
	
	public Employee(int emId,String emName)
	{
		this.empId=emId;
		this.emName=emName;
	}
	public void printDetales()
	{
		System.out.println("Employee id=" +empId);
		System.out.println("Employee Name=" +emName);
		
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee ob=new Employee(101,"Adhya");
		ob.printDetales();
		Employee ob2=new Employee(102,"Arya");
		ob2.printDetales();
	}

}
