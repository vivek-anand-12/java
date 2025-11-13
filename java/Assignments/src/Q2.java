import java.util.Scanner;
public class Q2 
{

	public static void main(String[] args) 
	{
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter base");
	int b=sc.nextInt();
	System.out.print("Enter power");
	int p=sc.nextInt();
    int res=result(b,p);
	System.out.println("result is"+res);
	}
	public static int result(int b, int p)
	{
		int Result=1;
		for(int i=1; i<=p; i++)
		{
			 Result=Result*b;
		}
		return Result;
	}
}
