package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Palindrome_number {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		int copy=num;
		int rev = 0;
		
		while(num!=0)
		{
			rev=rev*10+num%10;//12
			num/=10;//12
		}
		if(rev==copy)
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("not a palindrome");
		}

	}

}
