
public class Q20 {
	public static int Armstrong(int a)
	{
		int s=0;
		while(a!=0)
		{
			int d=a%10;
			s=(int)(s+Math.pow(d,3));
			a=a/10;
		}
		return s;
	}

	public static void main(String[] args) {
		int c=0;
		for(int i=101; i<1000; i++)
		{
			int k=(int)(Math.random()*899)+101;
			System.out.println(k);
			int m=Armstrong(k);
			if (k==m)
				c++;
		}
		System.out.println("The total no. of armstrong nos. are"+" "+c);

	}

}
