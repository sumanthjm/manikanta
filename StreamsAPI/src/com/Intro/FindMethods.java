package com.Intro;

import java.lang.foreign.Linker.Option;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class FindMethods {

	public static void main(String[] args) {
		
//		List<Integer> list1=Arrays.asList(1,2,3,2,1);//value list
//		List<Integer> list1=Arrays.asList();//empty list
//		//-------------------------------------------------------
//		//using firstFind
//		Optional<Integer> firstEle=list1.stream().findFirst();
//		if(firstEle.isPresent()) {
//			System.out.println(firstEle.get());
//		}
//		else {
//			System.out.println("stream is empty");
//		}
//		//-------------------------------------------------------
		
//		//-------------------------------------------------------
		//findany
//		Optional<Integer> findEle=list1.stream().findAny();
//		if(findEle.isPresent()) {
//			System.out.println(findEle.get());
//		}
//		else {
//			System.out.println("stream is empty");
//		}
//		//-------------------------------------------------------
		
//		//-------------------------------------------------------
		
		Stream<Integer> st=Stream.of(1,2,3,4,5,6,7,8,9,11);
		
		System.out.println("count :"+st.count());//counting
		
		Stream<Integer> st2=Stream.of(1,2,3,4,5,6,7,8,9,11); //here create new stream because above one stream is suffiecient for only one operaration
		Integer minEle=st2.min(Comparator.comparing(Integer::valueOf)).get();
		System.out.println("minimum: "+minEle);
		Stream<Integer> st3=Stream.of(1,2,3,4,5,6,7,8,9,11); //here create new stream because above one stream is suffiecient for only one operaration
		Integer maxElm=st3.max(Comparator.comparing(Integer::valueOf)).get();
		System.out.println("maximum: "+maxElm);
		
//		if u want to use same stream for 2 operation go for list
		
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,11);

        long count = numbers.stream().count();
        System.out.println("Count: " + count);

        int mimEle = numbers.stream().min(Comparator.naturalOrder()).get();
        System.out.println("Minimum: " + mimEle);
        int maxEle = numbers.stream().max(Comparator.naturalOrder()).get();
        System.out.println("Maximum: " + maxEle);
		
		
	}
}















































