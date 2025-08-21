package com.Method.References;

import java.util.function.BiFunction;
import java.util.function.Function;

public class StaticMethodsDemo {
	public static int add(int a ,int b) 
	{
		return (a+b);
	}

	public static void main(String[] args) {
		//lambda expression
//		Function<Integer, Double> fun =(n)-> Math.sqrt(n);
//		System.out.println(	fun.apply(144));
		
		//using method refrences
		Function<Integer, Double> funReferences =Math::sqrt;
		System.out.println(	funReferences.apply(144));
		
//		BiFunction<Integer, Integer ,Integer> add = (a,b)-> StaticMethodsDemo.add(a, b);
//		System.out.println(add.apply(4,5));
		
		BiFunction<Integer, Integer ,Integer> add =  StaticMethodsDemo::add;
		System.out.println(add.apply(40,50));
	}
	
}
