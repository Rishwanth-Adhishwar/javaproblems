package vinsinfo_drive_preparation;

import java.util.*;
public class Right_Rotation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter size of array: ");
		int n=sc.nextInt();
		
		int a[]=new int[n];
		System.out.print("Enter array Elements: ");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.print("Enter Rotation Times: ");
		int k=sc.nextInt();
		k=k%n;
		
		for(int i=0;i<k;i++)
		{
			int last=a[n-1];
			for(int j=n-1;j>0;j--)
			{
				a[j]=a[j-1];
			}
			a[0]=last;
		}
		
		for(int i=0;i<n;i++)
		{
			System.out.print(a[i]+" ");
		}

	}

}
