package vinsinfo_drive_preparation;

import java.util.Scanner;

public class String_Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String word=sc.nextLine();
		int l=word.length();
		String rev="";
		
		for(int i=l-1;i>=0;i--)
		{
			rev=rev+word.charAt(i);
		}
		if(rev.equals(word))
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not Palindrome");
		}
		
		

	}

}
