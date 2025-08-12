package lab2;
import java.util.Scanner;
public class str {
	public static void main(String[] arg)
	{
		Scanner sc=new Scanner(System.in);
		String a="hello";
		String b="hello";
		//b=sc.next();
		if(a==b)
			System.out.println("Yes");
		else
			System.out.println("no");
		if(a.equals(b))
			System.out.println("Equal");
		else
			System.out.println("Not equal");
		
	}

}
