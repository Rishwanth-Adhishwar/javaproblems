package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Prime_Check {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int count=0;
		int n =sc.nextInt();
		if(n<=1)
		{
			System.out.println("Not a Prime Number");
			return;
		}
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println("Prime Number");
		}
		else
		{
			System.out.println("Not a Prime Number");
		}

	}

}
