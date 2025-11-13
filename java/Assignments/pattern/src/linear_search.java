import java.util.Scanner;
public class linear_search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		int Ar[]=new int[n];
		System.out.println("Enter the array elements");
		for(int i=0;i<Ar.length;i++) {
			Ar[i]=sc.nextInt();
		}
		System.out.println("enter the number to be search");
		int key=sc.nextInt();
		for(int i=0;i<Ar.length;i++) {
		
			if(Ar[i]==key) {
				System.out.println("The number "+key+"present at index "+i);
			}
		}
	}

}
