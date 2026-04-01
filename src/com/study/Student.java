package com.study;

public class Student {
	private String name;
	private String gender;
	private int age;
	

	public static void main(String[] args) {
Student s1 = new Student();
        
        // Set values using setters
        s1.setName("Rahul");
        s1.setAge(20);
        s1.setGender("male");

        // Access values using getters
        System.out.println("Student Name: " + s1.getName());
        System.out.println("Student Age: " + s1.getAge());
        System.out.println("Student Gender: " + s1.getAge());
		// TODO Auto-generated method stub

	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		 if (age > 0) {
	            this.age = age;
	        } else {
	            System.out.println("Age must be positive");
	        }
	    }


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}

}
