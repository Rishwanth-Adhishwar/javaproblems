package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Lcm_Gcd_Two_Numbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int min=Math.min(n1, n2);
		int gcd=1;
		for(int i=1;i<=min;i++)
		{
			if(n1%i==0 &&n2%i==0)
			{
				gcd=i;
			}
		}
		int lcm=(n1*n2)/gcd;
		
		System.out.println("Lcm: "+lcm);
		System.out.println("Gcd: "+gcd);

	}

}
