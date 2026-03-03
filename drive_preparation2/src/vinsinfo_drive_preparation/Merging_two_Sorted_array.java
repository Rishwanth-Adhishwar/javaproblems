package vinsinfo_drive_preparation;

import java.util.Arrays;
import java.util.Scanner;

public class Merging_two_Sorted_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
	    int n1=sc.nextInt();
	    int a[]=new int[n1];
		for(int i=0;i<n1;i++)
		{
			a[i]=sc.nextInt();
		}
	    int n2=sc.nextInt();
	    int b[]=new int[n2];
		for(int i=0;i<n2;i++)
		{
			b[i]=sc.nextInt();
		}
		
		int c[]=new int[n1+n2];
		int k=0;
		
		for(int i=0;i<n1;i++)
		{
			c[k]=a[i];
			k++;
		}
		for(int i=0;i<n2;i++)
		{
			c[k]=b[i];
			k++;
		}
		Arrays.sort(c);
		for(int i=0;i<n1+n2;i++)
		{
			System.out.print(c[i]+" ");
		}

	}

}
