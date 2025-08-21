package com.InterfaceMethods;

interface Vehicle {
	String getBrand();
	
	String speedUp();
	
	String slowDown();
	 
	default String turnAlaramOn() {
		return "Alaram is oning";
	}
	default String turnAlaramOff() {
		return "Alaram is Offing";
	}
	
    static String model() {
		return "v.186";
	}
}

class Car implements Vehicle{

	@Override
	public String getBrand() {
		// TODO Auto-generated method stub
		return "BMW";
	}

	@Override
	public String speedUp() {
		// TODO Auto-generated method stub
		return "Car is speeding up";
	}

	@Override
	public String slowDown() {
		// TODO Auto-generated method stub
		return "Car is speeding Down";
	}
	
}



public class DefaultDemo1 {
	public static void main(String[] args) {
		
		Vehicle v1=new Car();
		System.out.println(v1.getBrand());
		System.out.println(v1.speedUp());
		System.out.println(v1.slowDown());
		System.out.println(v1.turnAlaramOn());
		System.out.println(v1.turnAlaramOff());
		System.out.println(Vehicle.model());
	}
}
