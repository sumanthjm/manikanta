package com.Modules;

//class ThreadDemo implements Runnable{
//
//	@Override
//	public void run() {
//	System.out.println("run method the calling");
//	System.out.println("----------------------------------");
//	}
//}
public class RunDemo {

	public static void main(String[] args) {
		
	
		 Runnable running=() ->{  
			 System.out.println("run methiod is called");
		 };                                         // usimg lamda expressions
		 running.run();
		 
		 Thread t1=new Thread(running);
		 t1.start();                                 //usiing multithreading 
	}
}
