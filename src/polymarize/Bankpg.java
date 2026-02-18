package polymarize;

import java.util.Scanner;

interface BankM{
	public void accountDetales();
	public void balance();
	public void widraw();
	public void deposite();
	
}
class FederalBank implements BankM{
	int accntnum;
	int balance=100000;
	static String bankName="Federal Bank";
	int widrw;
	int deposit;
	Scanner sc=new Scanner (System.in);

	@Override
	public void accountDetales() {
		System.out.println("Enter your Account number");
		accntnum=sc.nextInt();
		System.out.println("Your account detales are:"+"\n"+"acconum"+"\n"+"currentblnce"+"\n"+"finalbalance"+"\n"+"deposit");

		
	}

	@Override
	public void balance() {
		
		System.out.println("your Current Balance is:"+balance);
		
	}

	@Override
	public void widraw() {
		
		System.out.println("Enter the amount to widraw:");
	widrw=sc.nextInt();
		balance=balance+deposit;
		System.out.println("your final Balance is:"+balance);
	}
	

	@Override
	public void deposite() {
		System.out.println("Enter the amount to deposite :");
		deposit=sc.nextInt();
		balance=balance+deposit;
		System.out.println("your final balance is:"+ balance);
		}
	
}

public class Bankpg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FederalBank ob= new FederalBank ();
ob.accountDetales();
ob.balance();
ob.widraw();
ob.deposite();
      ob.
	}

}
