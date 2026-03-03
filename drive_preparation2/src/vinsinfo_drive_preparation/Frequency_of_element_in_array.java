package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Frequency_of_element_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
			
		}
		
		for(int i=0;i<n;i++)
		{
			if(a[i]==-1) continue;
			int c=1;
			for(int j=i+1;j<n;j++)
			{
				if(a[i]==a[j])
				{
					c++;
					a[j]=-1;
				}
			}
			System.out.println(a[i]+"comes"+c+"times");
			
		}

	}

}
