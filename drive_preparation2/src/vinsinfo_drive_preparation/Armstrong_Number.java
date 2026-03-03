package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Armstrong_Number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int check=n;
		int length=0;
		int temp=n;
		double sum=0;
		
		while(temp!=0)
		{
			temp=temp/10;
			length++;
		}
		while(n!=0)
		{
			sum=sum+Math.pow(n%10,length);
			n/=10;
		}
		
		if(check==sum)
		{
			System.out.println("Armstrong Number");
		}
		else
		{
			System.out.println("Not a Armstrong Number");
		}

	}

}
