package object;

public class Bank {
	
	String accountName;
	int accountNumber;
	int phnNumber;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
Bank ob1=new Bank();

ob1.accountName="Anjana";
ob1.accountNumber=122;
ob1.phnNumber=635489;
ob1.display();
	}

public void display()
{
	System.out.println(accountName);
	System.out.println(accountNumber);
	System.out.println(phnNumber);
}
}