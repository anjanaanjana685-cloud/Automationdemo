package oopsConcepts;


class Candidates{
	
	private int candidtid;
	private String candtname;
	public int getCandidtid() {
		return candidtid;
	}
	public void setCandidtid(int candidtid) {
		this.candidtid = candidtid;
	}
	public String getCandtname() {
		return candtname;
	}
	public void setCandtname(String candtname) {
		this.candtname = candtname;
	}
	

	
}

public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Candidates ob=new Candidates();
ob.setCandidtid(101);
ob.setCandtname("Anu");
System.out.println(ob.getCandidtid());
System.out.println(ob.getCandtname());
	}

}
