package com.study;
import java.util.Scanner;
public class OddNum {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter the odd number");
int n=sc.nextInt();
if(n%2 !=0)
{
	System.out.println(n+":odd number");
}
else
{
	System.out.println(n+":even number");
}
	}

}
