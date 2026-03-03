package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Odd_Even_count_array {

	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int a[]=new int[n];
    int odd=0,even=0;
	for(int i=0;i<n;i++)
	{
		a[i]=sc.nextInt();
		if(a[i]%2==0)
		{
			even++;
		}
		else if(a[i]==0)
		{
			continue;
		}
		else
		{
			odd++;
		}
	}
	System.out.println("Odd: "+odd);
	System.out.println("Even: "+even);


	}

}
