package com.study;

public class ReverseString {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		String str="Ankith";
		String s2=" ";
		//1.by using chartAt();
		for(int i=str.length()-1;i>0;i-- )
		{
			s2=s2+str.charAt(i);
		}
		
		System.out.println(s2);
		//palindrome are not
		if(str.equalsIgnoreCase(s2))
		{
		System.out.println("palandrome");
		}
		else
		{
			System.out.println(" not palandrome");
		
		}

	}

}
