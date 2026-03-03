package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Word_count_in_sentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		int c=1;
		s=s.trim();
		char ch[]=s.toCharArray();
		
		if(s.isEmpty())
		{
			System.out.println(0);
			return;
		}
		for(int i=0;i<ch.length;i++)
		{
			if(ch[i]==' ' && ch[i+1]!=' ')
			{
				c++;
			}
		}
		System.out.println(c);
	}

}
//i_luv_u->7