package polymarize;

 abstract class Car{
	
	abstract public void milage();
	public void speedLimit()
	{
		 System.out.println("Car Speed Limit");
	 }
 }
	class Kia extends Car{

		@Override
		public void milage() {
			// TODO Auto-generated method stub
			System.out.println("Kia - Milage");
		}
		
	}
	 class Lexus extends Car
	 {

		@Override
		public void milage() {
			// TODO Auto-generated method stub
			System.out.println("Lexus Milage");
		}
		 
	 }
 
 
public class Abstractmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Kia ob=new Kia();

ob.milage();
ob.speedLimit();

	}

}
