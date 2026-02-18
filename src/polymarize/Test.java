package polymarize;
interface Basicanimal{
	public void eat();
	public void sleep();
	
}
class Monkey{
	public void jump () {
		System.out.println("Monkey jumping");
		
	}
		public void bite() {
			System.out.println("Monkey is biting");
		}
	}

class Human extends Monkey implements Basicanimal{

	@Override
	public void eat() {
		System.out.println("Human eating");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void sleep() {
		System.out.println("Human sleeping");
		// TODO Auto-generated method stub
		
	}
	
	
	
	
}
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Human ob= new Human();
ob.jump();
ob.bite();
ob.eat();
ob.sleep();
	}

}
