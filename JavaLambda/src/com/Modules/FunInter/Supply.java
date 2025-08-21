package com.Modules.FunInter;

import java.time.LocalDateTime;
import java.util.function.Supplier;

//class Supplydemo implements Supplier<LocalDateTime>{
//	@Override
//	public LocalDateTime get() {
//		return LocalDateTime.now();
//	}
//}
public class Supply {

	public static void main(String[] args) {
		
		Supplier<LocalDateTime> time= () -> LocalDateTime.now();
//		Supplier<LocalDateTime> time= () ->
//		{
//			return LocalDateTime.now();
//		};
		System.out.println(time.get());
	}
}
