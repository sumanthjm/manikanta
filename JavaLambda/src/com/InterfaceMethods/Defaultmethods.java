package com.InterfaceMethods;

//Interface

interface Shape {
void draw(); // abstract method
default void m1() {
	System.out.println("hellow");
}
}

//Implementing classes
class Square implements Shape {
	public void draw() {
		System.out.println("Drawing a Square");
	}
}

class Rectangle implements Shape {
public void draw() {
   System.out.println("Drawing a Rectangle");
  }
}

class Circle implements Shape {
public void draw() {
   System.out.println("Drawing a Circle");
}
}
//Main class
public class Defaultmethods {
public static void main(String[] args) {
   
	Circle c1=new Circle();
	c1.m1();
}
}












