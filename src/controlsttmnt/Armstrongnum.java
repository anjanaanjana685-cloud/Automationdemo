package controlsttmnt;

public class Armstrongnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=153;
		int temp=n;
		int rem=0;
		int sum=0;
		while (n>0)
		{
			rem=n%10;
			sum=sum+rem*rem*rem;
			n=n/10;
		}
			
				if(temp==sum)
				{
					System.out.println("Entered number is an armstro number");
				}
						
					else {
						
						System.out.println("Not an armsto number");

						
					}
				}
			}
		
	


