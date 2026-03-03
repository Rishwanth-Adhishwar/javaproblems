package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Toogle_Casing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		
		char a[]=s.toCharArray();
		
		for(int i=0;i<a.length;i++)
		{
			if(Character.isUpperCase(a[i]))
			{
				a[i]=Character.toLowerCase(a[i]);
			}
			else if(Character.isLowerCase(a[i]))
			{
				a[i]=Character.toUpperCase(a[i]);
			}
		}
		String res=new String(a);
		
		System.out.println(res);

	}

}
