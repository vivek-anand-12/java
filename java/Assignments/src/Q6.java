import java.util.Scanner;
public class Q6 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value of m:" );
		int a=sc.nextInt();
		System.out.print("Enter the value of n:");
		int b=sc.nextInt(), fact=1;
		for(int i=a; i<=b; i++)
		{
			for(int j=1; j<=i; j++)
			{
				fact=fact*j;
				
			}
			System.out.println("Factorial of"+" "+i+":"+" "+fact);
			fact=1;
		}
		
	}

}
