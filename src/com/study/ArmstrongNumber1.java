package com.study;

public class ArmstrongNumber1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int n=231,sum=0,temp=n;
while(n !=0)
{
	int d=n%10;
	sum +=d*d*d;
	n/=10;
}
System.out.println(sum==temp);
	}

}
