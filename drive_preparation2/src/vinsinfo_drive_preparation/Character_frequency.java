package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Character_frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String word=sc.nextLine();
		
		char a[]=word.toCharArray();
		for(int i=0;i<a.length;i++)
		{
			if(a[i]=='\0')
			{
				continue;
			}
			int c=1;
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					c++;
					a[j]='\0';
				}
			}
			System.out.println(a[i]+" comes "+c+" Times");
		}

	}

}
