import java.util.Scanner;
public class Q4 {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter any number");
		int n=sc.nextInt();
		int rev=0;
		while(n!=0)
		{
			rev=rev*10+n%10;
			n=n/10;
		}
		int i=2, j=0;
		while(i<=rev/2)
		{
			if(rev%2==0)
			{
				j++;
			}
			i++;
		}
			if(j==0)
			{
				System.out.print("It is a twisted prime");
			}
			else
				System.out.print("It is not a twisted prime");
			}
		}
