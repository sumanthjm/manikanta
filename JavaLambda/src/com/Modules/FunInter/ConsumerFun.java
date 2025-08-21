package com.Modules.FunInter;

import java.util.function.Consumer;

//class consum implements Consumer<String>{
//
//	@Override
//	public void accept(String t) {
//		System.out.println(t);
//	}
//}

public class ConsumerFun {

	public static void main(String[] args) {
		Consumer<String> con=(String t)-> System.out.println(t);
		con.accept("hello world");
	}
}
