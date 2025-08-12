package lab2;
import java.util.Scanner;
public class met {
	public static void main(String[] arg)
	{
		Scanner sc=new Scanner(System.in);
		String a;
		a=sc.next();
		char b=a.charAt(2);
		int c=a.length();
		String d=a.toUpperCase();
		String e=a.toLowerCase();
		String f=a.substring(0,5);
		boolean g=a.contains("Hel");
		String h=a.replace("h","b");
		System.out.println("Original string is "+a+"\nThe charater at second index is "+b+"\nLength of string is +"+c+" "+d+" "+e+" "+f+" "+g+" "+h);
	}

}
