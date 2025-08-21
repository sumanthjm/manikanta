package com.Modules.FunInter;

import java.util.function.Function;
public class FunDemo 
{
	public static void main(String[] args) {
		
//		Function<String, Integer> fun = new FunDemo1();
//		System.out.println(fun.apply("mani"));
		
		Function<String, Integer> FunDemo1= (String s) -> {
			System.out.println(s);
			return s.length();
			};
		Integer result=FunDemo1.apply("mani");
		System.out.println(result);
	}
}
