package Laasy;
import java.util.Scanner;
public class Bill {
	public static void main(String[] arg)
	{
		Scanner sc=new Scanner(System.in);
		float b,g,m;
		System.out.println("Enter the Bill amount ,GST and Maintainence");
		b=sc.nextFloat();
		g=sc.nextFloat();
		m=sc.nextFloat();
		float totalB=b+g+m;
		char a;
		System.out.println("Is coustmer loyal?(y/n)");
		a=sc.next().charAt(0);
		if(a=='n')
		{
			System.out.println("Item sum amount = "+b+"\nGST ="+g+" \nMaintainence = "+m+"\nFinal bill amount is = "+totalB);
		}
		else
		{
			float disc;
			float totalA;
			if(totalB>=100)
			{
				disc=totalB/10;
				totalA=totalB-disc;
			}
			else
			{
				disc=totalB*0.05f;
				totalA=totalB-disc;
			}
			
			System.out.println("Item sum amount = "+b+"\nGST ="+g+" \nMaintainence = "+m+"\nBill amount before discount is = "+totalB+"\nDiscount amount = "+disc+"\n The final bill amount is "+totalA);
			
		}
	}
}
