package com.Modules;

//Interface
@FunctionalInterface
interface Shape {
 void draw(); // abstract method
}
//Implementing classes
//class Square implements Shape {
//	public void draw() {
//		System.out.println("Drawing a Square");
//	}
//}
//class Rectangle implements Shape {
// public void draw() {
//     System.out.println("Drawing a Rectangle");
// }
//}
//class Circle implements Shape {
// public void draw() {
//     System.out.println("Drawing a Circle");
// }
//}
//Main class
public class Demo {
 public static void main(String[] args) {
     // Polymorphism: interface reference → object
     Shape square = ()-> System.out.println("Drawing a Square");
     Shape rectangle = ()-> System.out.println("Drawing a Reactanle");
     Shape circle = ()-> System.out.println("Drawing a circle");
     
     square.draw();
     rectangle.draw();
     circle.draw();
     System.out.println("------------------------------------------------");
     print(square);
     print(rectangle);
     print(circle);
     System.out.println("------------------------------------------------");
     print(()-> System.out.println("Drawing a Square"));
     print(()-> System.out.println("Drawing a Reactanle"));
     print( ()-> System.out.println("Drawing a circle"));
 }
 public static void print(Shape ref) {
	 ref.draw();
 }
}















