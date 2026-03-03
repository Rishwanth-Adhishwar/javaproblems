package vinsinfo_drive_preparation;

import java.util.Scanner;

public class square_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			for(int j=n-1;j>=i;j--)
			{
				System.out.print("* ");
			}
			System.out.println("  ");
		}
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n-i-1;j++)
			{
				System.out.print("  ");
			}
			for(int k=0;k<2*i+1;k++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
		
	

	}

}
