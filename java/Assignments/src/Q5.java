import java.util.Scanner;
public class Q5 {

  public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  System.out.print("Enter 1st number");
	  int a=sc.nextInt();
	  System.out.print("Enter 2nd number");
	  int b=sc.nextInt(), m=0;
	  for(int i=a; i<b; i++)
	  {
		  for(int j=2; j<=i/2; j++)
		  {
			  if(i%j==0)
			  {
				  m++;
			  }
			  if(m==0)
			  {
				  System.out.print("The prime numbers between"+ a+ "&"+ b+ ":"+ i);
			  }
			  else
				  m=0;
		  }
	  }
  }
}
   
