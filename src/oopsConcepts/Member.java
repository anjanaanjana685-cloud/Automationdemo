package oopsConcepts;

class Member1 {
 
	String name;
	int age;
	int phneno;
	String address;
	int salary;
	
	public void printDetales() 
	
	{
		System.out.println("name:"+name);
		System.out.println("age:"+age);
		System.out.println("phneno:"+phneno);
		System.out.println("address:"+address);
		System.out.println("salary:"+salary);	
	}
}
	class Employee extends Member1{
			String memberspecialization;
			
			 			
			}
			class Manager extends Member1{
				String Department;
				 
				
				}
			
		
	public class Member {
		
	
	public static void main(String[] args) {
	
  Member1 ob= new Member1();
  Accessmodifier ob1=new Accessmodifier();
  ob.
   ob.name="Anu";
   ob.age=25;
   ob.address="rose";
   ob.salary=25000;	
   ob.printDetales();
   
    
	Employee ob1=new Employee();
	String s=ob1.memberspecialization="Mca";
	System.out.println(s);
	
	Manager ob2=new Manager();
	String s1=ob2.Department="HR";
	System.out.println(s1);
	
   
   
	
   
   
   
	}

	}

