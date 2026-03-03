package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Search_element_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.print("Enter the element to be searched: ");
		int key=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			if(a[i]==key)
			{
				System.out.println("Element Found at index: "+i);
			}
		}
		

	}

}
