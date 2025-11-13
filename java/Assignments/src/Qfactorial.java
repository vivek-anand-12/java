import java.util.*;
public class Qfactorial {
	public static int Factorial(int n)
	{
		int fact=1;
		for(int i=1; i<=n; i++)
		{
			fact=fact*i;
		}
		return fact;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int Fact=Factorial(n);
		System.out.println(Fact);

	}

}
 