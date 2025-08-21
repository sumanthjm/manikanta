package com.OptionalClass;

import java.util.Optional;

public class OptionalClassDemo1 {

	public static void main(String[] args) throws IllegalAccessException {
		// of , empty ,ofnullable
		
		String gender="MALE";
//		String gender=null;
		String email="mani@gmail.com";
//		String email=null;
//		Optional<Object> optObj1=Optional.empty();
//		System.out.println(optObj1);
//		
//		Optional<String> emailOpt =Optional.of(email);
//		System.out.println(emailOpt);

//		Optional<String> emailOptOf =Optional.ofNullable(email);
//		System.out.println(emailOptOf);
		
		//inbuilt methods get(),is present()
//		Optional<String> emailOptOf1 =Optional.ofNullable(email);
//		System.out.println(emailOptOf1.get());
//		
//		Optional<String> emailOptOf2 =Optional.ofNullable(email);
//		System.out.println(emailOptOf2.isPresent());
		
		Optional<String> emailOptOf3 =Optional.ofNullable(email);
		
		//without using orelse Inbulit methods
//		if (emailOptOf3.isEmpty()) {
//			System.out.println("value not present");
//			email="sumanthjm@gmail.com";
//			System.out.println(email);
//		}
//		else {
//			System.out.println(emailOptOf3.get());
//		}
		
		// using orelse Inbulit methods
		
//		System.out.println(emailOptOf3);
//		String defaultEmail=emailOptOf3.orElse("sumanthjm@gmail.com");//
//		// using orelseGet Inbulit methods
//		String defaultGetEmail=emailOptOf3.orElseGet(() -> "sumanthjm@gmail.com");//		
//		System.out.println(defaultEmail);
//		System.out.println(defaultGetEmail);
		
//		//orElseThrow
//		String defaultEmailThrow=emailOptOf3.orElseThrow();//
//		System.out.println(defaultEmailThrow);
//		
//		//orElseThrow using lambda
//		String defaultEmailThrowLambda=emailOptOf3.orElseThrow(() -> new IllegalAccessException("not exits"));//
//		System.out.println(defaultEmailThrow);
		
		//if present()
//		Optional<String> pre=Optional.of(gender);
//		pre.ifPresent((s) -> System.out.println(s+" == is prsent"));
		
		
		if(gender != null && gender.contains("MALE")) {
			System.out.println("its male ");
		}
		else {
			System.out.println("its not male ");			
		}
		//filter
		Optional<String> pre=Optional.of(gender);
		pre.filter(res -> res.contains("MALE"))
		.map(String:: trim)
		.ifPresent((res)-> System.out.println(res));
		
		
	}

}
















