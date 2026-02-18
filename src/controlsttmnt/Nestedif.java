package controlsttmnt;

public class Nestedif {

	public static void main(String[] args) {
	
		// TODO Auto-generated method stub

		 int age=18;
		
		int weight=40;
		if (age>=18)
		{
		if(weight>=50)
		 {
			System.out.println("eligble For blood Donation");
			 
		 }
		else
			
		{
			System.out.println("not Eligble:under weight");
			
			
		}
		}
		
		else
			
		{ 
			System.out.println("not eligble:minor");
		}
	}

}

