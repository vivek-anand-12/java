import java.util.*;
public class Q19 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of array:"+" ");
		int size=sc.nextInt();
		
		int numbers[]=new int[size];
		System.out.print("Enter elements of array:"+" ");
		for(int i=0; i<size; i++)
		{
			numbers[i]=sc.nextInt();
		}
		for(int i=0; i<size; i++)
		{
			System.out.println(numbers[i]);
		}
	}

}
