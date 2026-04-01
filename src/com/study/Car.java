package com.study;

public class Car {
	String color;
	String model;
	int price;
	int speed;
	
	void c1()
	{
	System.out.println("enter the car color :" + color);
	}
	void c2()
	{
		System.out.println("enter the car price :" + price);
	}
	void c3()
	{
		System.out.println("enter the car speed :" + speed);
	}
	void c4()
	{
		System.out.println("enter the car  :" + model);
	}


	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
Car b=new Car();
b.color="red";
b.model="bmw";
b.price=2000000;
b.speed=120;
b.c1();
b.c2();
b.c3();
b.c4();

	}

	}
