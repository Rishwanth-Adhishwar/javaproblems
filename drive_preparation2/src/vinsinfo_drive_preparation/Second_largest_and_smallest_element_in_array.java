package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Second_largest_and_smallest_element_in_array {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int a[]= new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++)
		{
			for(int j=i+1;j<n;j++)
			{
				if(a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}

		System.out.println("Second Largest: "+a[n-2]);
		System.out.println("second Smallest: "+a[1]);
	}

}
