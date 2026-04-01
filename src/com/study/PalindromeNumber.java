package com.study;

public class PalindromeNumber {

	public static void main(String[] args) {
	
		// TODO Auto-generated method stub
		int n=232,temp=n,rev=0;
		while(n != 0)
		{
			rev= rev*10+n %10;
			n /=10;
		}
	  System.out.println(temp == rev);
}
	}


