package Char;
import java.util.Scanner;
public class check {
	public static void main(String[] arg)
	{
		Scanner sc=new Scanner(System.in);
		char a;
		a=sc.next().charAt(0);
		if(a>=67 && a<=90 || a>=97 && a<=122)
		{
			if(a=='a' ||a=='e' || a=='i' ||a=='o' || a=='u'||a=='A' ||a=='E' || a=='I' ||a=='O' || a=='U')
				System.out.println(a+"Is an alphabet");
			else
				System.out.println(a+"Is not an alphabet");
		}
		else
			System.out.print(a+" is not a alphabet");

	}
}
