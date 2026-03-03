package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Remove_Duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		
		char a[]=s.toCharArray();
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					a[i]='*';
				}
			}
		}
		for(int i=0;i<a.length;i++)
		{
			if(a[i]!='*')
			{
				System.out.print(a[i]);
			}
		}

	}

}
