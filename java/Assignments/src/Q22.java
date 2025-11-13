import java.util.*;
public class Q22 {
	
	public static void fibonacci(int a,int b,int n) {
		
		int c=0;
		while((a+b)<n)
		{
			c=a+b;
			System.out.print(c+",");
			a=b;
			b=c;
		}
	}
		public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the last number");
		int n=sc.nextInt();
		int a=0;
		int b=1;
		System.out.print(a+",");
		System.out.print(b+",");
		fibonacci(a,b,n);
	}
}
