package string;

public class StringMethds {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s ="hello";

		String s1="hello oct batch";
		
		String s2= "Hello";
		
		//concat()
		System.out.println(s.concat(s1));
		System.out.println(3+5+s+8+2+s1);
		
		//contains
		System.out.println(s1.contains(s2));
		System.out.println(s1.contains(s));
		
		//equqal and ingnor equal
	
		System.out.println(s1.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
		
		//startswith & endswith
		
		System.out.println(s1.startsWith("hello"));
		System.out.println(s1.endsWith("Batch"));
	System.out.println(s1.endsWith("Batch"));
	
	
	//trim
	String s3="      welcome";
	System.out.println(s3);
	System.out.println(s3.trim());
	
	//length
	String s4="Good morning";
	System.out.println(s4.length());
	//charAt
	System.out.println(s4.charAt(5));
	
	System.out.println(s4.charAt(4));
	
//substring
	System.out.println(s4.substring(0, 4));
	System.out.println(s4.substring(0));
	System.out.println(s4.substring(5,8));
	
	//split
	
	String s5="Hello welcome to Luminar";
	String[] ar=s5.split(" ");
	
	for (String v:ar)
	{
		System.out.println(v);
		
		//charArray
		char[]c=s5.toCharArray();
		for(char v1:c)
		{
			System.out.println(v1);
			//replace
			System.out.println(s5.replace("Hello","hi"));
			//to uppercase & tolowecase
			
			System.out.println(s5.toUpperCase());
			System.out.println(s5.toLowerCase());
			
			//input=Hai
			//output=iaH
			
			
		}
		
		
		
		
		
		
		
		
		
		
	}
		
	
			
	}
	

}


