package com.Method.References;

import java.util.function.BiFunction;
import java.util.function.Function;
public class InstanceMethodOFOtrbitraryObject {

	public static void main(String[] args) {
		
		
		Function<String, String> fun=(String inp)-> {
			return inp.toUpperCase();
		};
		System.out.println(fun.apply("majhvfsvfghsvffvg"));
		
		BiFunction<String, String,String> fun2=( inp1, inp2)-> {
			return inp1+inp2;
		};
		System.out.println(fun2.apply("majhvfsvfghsvffvg","sfhb"));
	}
}
