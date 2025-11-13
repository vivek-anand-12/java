import java.util.*;
public class Q23 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string name");
		String s=sc.next();
		String rev="";
		for(int i=s.length()-1; i>=0; i--)
		{
			char c=s.charAt(i);
			rev=rev+c;
		}
		System.out.println(rev);
		if(s.equalsIgnoreCase(rev))
		{
			System.out.println("Palindrome");
		}
		else
			System.out.println("Not a palindrome");
	}

}
