package com.study;
import java.util.Scanner;

public class FibonaciSeries {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		//Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int count=10;
		int a=0;
		int b=1;
		int c=0;
		System.out.println(a+" "+b);
		for(int i=2;i<=count;i++)
		{
			c=a+b;
			System.out.println(c+ " ");
			a=b;
			b=c;
		}

	}
}

