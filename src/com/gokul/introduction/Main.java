package com.gokul.introduction;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {

		// TODO Auto-generated method stub
		Student[] student = new Student[5];
		// System.out.print(Arrays.toString(student));
		Student gokul = new Student(10, "Gokul007", 99.9f);
		Student random = new Student(gokul);
		// gokul.changeName("Gokul Sakthivel");
		Student random2 = new Student();
		random2.greet();
		System.out.println(random2.roll);
		/*
		 * System.out.println(gokul.name); System.out.println(gokul.marks);
		 */

	}
}

class Student {
	int roll;
	String name;
	float marks;

	/*
	 * Student() {
	 * 
	 * 
	 * 
	 * this.roll=32; this.name="Gokul"; this.marks=88.9f; }
	 */

	Student(Student other) {
		this.roll = other.roll;
		this.name = other.name;
		this.marks = other.marks;
	}

	Student() {
		this(7, "Dhoni", 5.0f);
	}

	Student(int roll, String name, float marks) {

		this.roll = roll;
		this.name = name;
		this.marks = marks;
	}

	void greet() {

		System.out.println("Hello My name is " + this.name);
	}

	void changeName(String newName) {

		this.name = newName;
	}

}
