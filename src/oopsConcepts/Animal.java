package oopsConcepts;

public class Animal {
	
	
	
	public void animalMethod()
	{
		System.out.println("Animal proerties");
	}
		class Dog extends Animal{
			public void dogMethod()
			{
				System.out.println("Dog properties");
				
			}
		}
		class Pup extends Dog{
			public void pupMethod()
			{
				System.out.println("Pup properties");
			}
			}
		public class Multilevelinheritance{
			
			
	
      
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Pup ob=new Pup();
		ob.pupMethod();
		ob.animalMethod();
		ob.animalMethod();
	}

		}
}


