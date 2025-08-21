package com.Modules;

interface Addable{
	int addition(int a,int b);
}

//class AddableImpl implements Addable{
//
//	@Override 
//	public int addition(int a, int b) {
//		return a+b;
//	}
//	
//}
public class Demo2 {

	public static void main(String[] args) {
//		Addable add=(int a,int b) ->{ return (a+b);};
//		Addable add=(a, b) -> (a+b);
		Addable add=(a, b) ->{
			int c=a+b;
			return (c);
		};
		System.out.println(add.addition(4, 4));
	} 
}
