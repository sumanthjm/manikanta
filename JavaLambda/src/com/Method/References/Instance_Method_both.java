package com.Method.References;

import java.util.function.BiFunction;
import java.util.function.Function;

interface Printable{
	void print(String msg);
}

//class print1 implements Printable{
//
//	@Override
//	public void print(String msg) {
//		// TODO Auto-generated method stub
//		System.out.println("demo 1 is perinting");
//	}
//	
//}

public class Instance_Method_both {
	public static int add(int a ,int b) 
	{
		return (a+b);
	}

	void display(String msg) {
		msg=msg.toUpperCase();
		System.out.println(msg);
	}
	public static void main(String[] args) {
		//lambda expression
		
//		BiFunction<Integer, Integer ,Integer> add = (a,b)-> Demo1.add(a, b);
//		System.out.println(add.apply(4,5));
		
//		BiFunction<Integer, Integer ,Integer> add =  StaticMethodsDemo::add;
//		System.out.println(add.apply(40,50));
		
		Instance_Method_both obj1=new Instance_Method_both();
		
//		Printable print1 = (String msg) -> System.out.println(msg);
//		print1.print("demo 1 is printing");
//		
//		Printable print2 = (String msg) -> obj1.display(msg);
//		print2.print("demo 1 is printing");
		
		Printable print3 = obj1::display;
		print3.print("demo 1 is printing");
		
	}
}






























