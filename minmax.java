package lab2;
import java.util.Scanner;
public class minmax {
	public static void main(String[] arg)
	{
		Scanner sc=new Scanner(System.in);
		int n;
		n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		int max=0,min=1000;
		for(int i=0;i<n;i++)
		{
			if(arr[i]>max)
				max=arr[i];
			if(arr[i]<min)
				min=arr[i];
		}
		System.out.println("The min is "+min+" The max is "+max);
	}

}
