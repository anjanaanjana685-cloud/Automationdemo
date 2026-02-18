package object;

public class Car {
	
	String carModel;
	String carColour;
	String carBrand;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Car ob1=new Car();
		ob1.carBrand="Kia";
		ob1.carColour="Black";
		ob1.carModel="Seltos";
		ob1.carDetles();
		
		Car ob2=new Car();
		ob2.carBrand="Toyota";
		ob2.carColour="White";
		ob2.carModel="Fortune";
		ob2.carDetles();
		
		Car ob3=new Car();
		ob3.carBrand="Suzuki";
		ob3.carColour="Blue";
		ob3.carModel="Swift";
		ob3.carDetles();
	}
	public void carDetles()
	{
		System.out.println(carModel);
		System.out.println(carBrand);
		System.out.println(carColour);
		
	}

}

