package com.Different.Interfaces;

import java.util.function.BiPredicate;

class BiPredicateDemo implements BiPredicate<String, String>{

	@Override
	public boolean test(String s1, String s2) {
		return s1.equalsIgnoreCase(s2);
	}
}

public class BiPredicateMain {

	public static void main(String[] args) {
		
		BiPredicateDemo b1=new BiPredicateDemo();		
		BiPredicate<String, String> bi1=( s1,  s2)-> s1.equals(s2);
		boolean check=bi1.test("sumanth", "sumanth");
		System.out.println(check);
		
		
//		checking for integeres
		BiPredicate<Integer, Integer> b3=( s1,  s2)-> s1>s2;
		BiPredicate<Integer, Integer> b4=( s1,  s2)-> s1==s2;
		boolean check3=b3.and(b4).test(33, 33);
		System.out.println(check3);
		
	}
}
