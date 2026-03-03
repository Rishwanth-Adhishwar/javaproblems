package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Number_frequency_count {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		for(int d=0;d<=9;d++)
		{
			int c=0;
			int copy=n;
			while(copy!=0)
			{
				int last=copy%10;
				if(last==d)
				{
					c++;
				}
				copy=copy/10;
			}
			if(c>0)
			{
				System.out.println(d+" comes "+c+"times ");
			}
		}

	}

}
