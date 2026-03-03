package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String w1=sc.nextLine().toLowerCase();
		String w2=sc.nextLine().toLowerCase();
		
		char a[]=w1.toCharArray();
		char b[]=w2.toCharArray();
		
		if(w1.length()!=w2.length())
		{
			System.out.println("Not Anagram");
			return;
		}
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{//      L>i
				if(a[i]>a[j])
				{
					char temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}	
		for(int i=0;i<b.length;i++)
		{
			for(int j=i+1;j<b.length;j++)
			{
				if(b[i]>b[j])
				{
					char temp1=b[i];
					b[i]=b[j];
					b[j]=temp1;
				}
			}
		}
		String u1=new String(a);
		String u2=new String(b);
		if(u1.equals(u2))
		{
			System.out.println("Anagram");
		}
		else
		{
			System.out.println("Not Anagram");
		}
		
		
		
	}

}
