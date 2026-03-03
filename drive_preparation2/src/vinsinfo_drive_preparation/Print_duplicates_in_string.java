package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Print_duplicates_in_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = new String(sc.nextLine());
		
		char a[]=s.toCharArray();
		int n=a.length;
		
		for(int i=0;i<n;i++)
		{
			if(a[i]=='*') continue;
			for(int j=i+1;j<n;j++)
			{
				if(a[i]==a[j])
				{
					System.out.println(a[i]);
					a[j]='*';
				}
			}
		}
		

	}

}
