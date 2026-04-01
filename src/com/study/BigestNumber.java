package com.study;
import java.util.Scanner;
public class BigestNumber {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the best number");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int n3=sc.nextInt();
		if(n1 > n2 && n1> n3 )
		{
			System.out.println("enter the  is largest");
			
		}
		else if(n2 > n1 && n2> n3 )
		{
			System.out.println("enter the  is largest");
		}
		else
		{
			System.out.println(n3+":enter the  is largest");
		}

	}

}
