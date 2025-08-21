package com.Intro;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class SortedStream {

	public static void main(String[] args) {
	
		List<String> lis= new ArrayList<String>();
		lis.add("banana");
		lis.add("apple");
		lis.add("graps");
//		List<String> str= lis.stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());
//		str.forEach(System.out::println);
//		lis.stream().sorted(Comparator.naturalOrder()).forEach(System.out::println);
//		lis.stream().sorted((o1,o2)->o1.compareTo(o2)).forEach(System.out::println);
		lis.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
//		lis.stream().sorted((o1,o2)->o2.compareTo(o1)).forEach(System.out::println);

}
}
