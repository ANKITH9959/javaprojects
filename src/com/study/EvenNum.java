package com.study;
import  java .util.Scanner;

public class EvenNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the NUmber");
		int n=sc.nextInt();
		
		if(n%2==0)
		{
			System.out.println(n +":even");
		}
		else {
					
			System.out.println(n +":Odd");	
			
		}

	}

}
