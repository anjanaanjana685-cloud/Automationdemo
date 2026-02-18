package oopsConcepts;

public class Animall {
	public void animalMethod() {
		System.out.println("Animal properties");
		
	}
}
	class Tiger extends Animall{
		public void tigerMethod() {
			System.out.println("Lion properties");
			
		}
		class Tiger extends Animall{
			public void tigerMethod()
			{
				System.out.println("Tiger properties");
			}
		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
 Lion ob=new Lion();
 ob.animalMethod();
 ob.animalMethod();
	}

}
