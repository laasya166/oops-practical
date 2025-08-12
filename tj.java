package Apples;
import java.util.Scanner;
public class tj {
	public static void main(String[] arg)
	{
		Scanner sc=new Scanner(System.in);
		int a,b;
		a=sc.nextInt();
		b=sc.nextInt();
		System.out.println("Tom has "+a+" apples , Jerry has "+b+" apples");
		if(b>a)
		{
			int temp;
			temp=a;
			a=b;
			b=temp;
			System.out.println("But tom wants more apples so Tom has "+a+" apples , Jerry has "+b+" appeles");
		}
		
		
	}

}
