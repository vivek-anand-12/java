import java.util.Scanner;
class Q3
{

	public static void main(String[] args) 
	{
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter first number");
	int a=sc.nextInt();
	System.out.print("Enter secon number");
	int b=sc.nextInt(), m=0;
	for(int i=1; i<a; i++)
	{
		if(a%i==0)
			m=m+i;
	}
	int n=0;
	for(int j=1; j<b; j++)
	{
		if(b%j==0)
			n=n+j;
	}
	if(m==b && n==a)
		System.out.print(a+"and"+b+"are amicable numbers");
	else
		System.out.print(a+"and"+b+"are not amicable numbers");
	}
			

}

