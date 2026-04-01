package com.study;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0,res,temp;
		int num=153;
		temp=num;
		while(num>0)
		{
		res=num%10;
		num=num/10;
		sum=sum+(res*res*res);
		}
		if(temp==sum)
		System.out.println(temp+"is amstrong");
		else
		System.out.println(temp+"is not amstrong");

	}

}
