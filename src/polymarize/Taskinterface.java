package polymarize;

 interface TvRemote
 {
	public void on();
	public void off();
 }
interface SmartTvRemote extends TvRemote{
	public void net();
	public void pendrive();
	
}
class Tv implements SmartTvRemote{
	

	

	@Override
	public void net() {
		System.out.println("Browsing internet");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void pendrive() {
		System.out.println("Open vedios");
		// TODO Auto-generated method stub
		
	}
	public class Taskinterface{
	
	public static void main(String[] args) {
		
		Tv ob=new Tv ();
		ob.on();
		ob.off();
	}
	}
	@Override
	public void on() {
		System.out.println("Tv on");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void off() {
		System.out.println("Tv off");
		// TODO Auto-generated method stub
		
	}
}

