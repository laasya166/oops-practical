package No;
import java.util.Scanner;
public class perf {
	public static void main(String[] arg)
	{
		Scanner sc=new Scanner(System.in);
		int n;
		n=sc.nextInt();
		int no=0;
		for(int i=1;i<n;i++)
		{
			if(n%i==0)
			no=no+i;
		}
		if(no==n)
		    System.out.println(n+" is a perfect no");
		else
			System.out.println(n+" is not a perfect no");
	}
}
