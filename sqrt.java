package Math;
import java.util.*;
public class sqrt {
	public static void main(String[] arg)
	{
		Scanner sc=new Scanner(System.in);
		int n;
		n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			double b=Math.sqrt(i);
			System.out.println(b);
		}
	}
}
