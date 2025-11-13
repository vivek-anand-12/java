import java.util.Scanner;
public class Q10 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the numbers");
		int n=sc.nextInt(), sum=0;
		int fact=1;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=i; j++)
			{
				fact=fact*j;
			}
			sum=sum+fact;
		}
		System.out.println(sum);

	}

}
