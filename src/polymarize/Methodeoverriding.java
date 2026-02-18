package polymarize;


class Parent1{

	public void job() {
		System.out.println("Engineer");
	}
	
	
}
class Son extends Parent1{
	
	 @Override
	public void job() {
		// TODO Auto-generated method stub
		super.job();
	}

	 {
		System.out.println("Doctor");
	}
}

public class Methodeoverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Son ob=new Son();
		ob.job();
	}

}
