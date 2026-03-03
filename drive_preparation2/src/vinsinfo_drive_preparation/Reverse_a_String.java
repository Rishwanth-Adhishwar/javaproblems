package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Reverse_a_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String word=sc.nextLine();
		int l=word.length();
		
		for(int i=l-1;i>=0;i--)
		{
			System.out.print(word.charAt(i));
		}
		
		
//		StringBuilder sb = new StringBuilder(word).reverse();
//		System.out.println(sb);
		
		

	}

}
