package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Fibonacci_Series {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int range=sc.nextInt();
		int first=0;
		int second=1;
		
		if(range>=1)
		{
			System.out.print(first+" ");
		}
		if(range>=2)
		{
			System.out.print(second);
		}
		for(int i=3;i<=range;i++)
		{
			int next=first+second;
			System.out.print(" "+next);
			first=second;
			second=next;
		}

	}

}
