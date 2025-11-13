import java.util.Scanner;
public class Q21 {
	public static int palindrome(int n) {
		int rev;
		for(rev=0; n!=0; n=n/10)
		{
			rev=rev*10+n%10;
		}
		return rev;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int m=palindrome(n);
		if(m==n)
		{
			System.out.println("Palindrome");
		}
		else
			System.out.println("Not a Palindrome");
		

	}

}
