package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Stron_Number {
	
	public static int fact(int n)
	{
		if(n<=1)
		{
			return 1;
		}
		return n*fact(n-1);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int check=n;
		while(n!=0)
		{
			int last=n%10;
			int res=fact(last);
			sum=sum+res;
			n/=10;
			
		}
		if(sum==check)
		{
			System.out.println("Strong Number");
		}
		else
		{
			System.out.println("not a Strong Number");
		}

	}

}
