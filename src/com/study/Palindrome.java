package com.study;

public class Palindrome {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		int n=454;
		int sum=0;
		int r=0;
		int temp=n;
		while(n>0);
		{
			r=n%10;
			sum=(sum*10)+r;
			n=n/10;
			
		}
		if(temp==sum)
			System.out.println("plandrome");
		else
			
			System.out.println("not plandrome");

	}
}

