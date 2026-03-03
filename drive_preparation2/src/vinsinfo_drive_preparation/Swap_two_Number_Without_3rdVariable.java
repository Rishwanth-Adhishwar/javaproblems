package vinsinfo_drive_preparation;

import java.util.Scanner;

public class Swap_two_Number_Without_3rdVariable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();//2
		int b=sc.nextInt();//3
		
		 a=a+b;//5
		 b=a-b;//5-3=2
		 a=a-b;//5-2=3
		System.out.println(a);
		System.out.println(b);
	}

}
