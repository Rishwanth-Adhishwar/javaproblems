package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Vowels_Cosonant {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String w = sc.nextLine().toLowerCase();
		int v=0,c=0;
		for(int i=0;i<w.length();i++)
		{
			if(w.charAt(i)=='a'||w.charAt(i)=='e'||w.charAt(i)=='i'||w.charAt(i)=='o'||w.charAt(i)=='u')
			{
				v++;
			}
			else
			{
				c++;
			}
		}
		System.out.println("Vowel: "+v);
		System.out.println("Consonent: "+c);
	}

}
