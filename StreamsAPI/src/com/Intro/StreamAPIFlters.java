package com.Intro;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPIFlters {

	public static void main(String[] args) {
		
		// filtering above 25000 using streamAPI methods
		List<Product> obj1=getProducts().stream().filter((p)->p.getPrice()>25000)
				.collect(Collectors.toList());
		Stream<Product> stream1=obj1.stream();
		stream1.forEach(System.out::println);
		
		// filtering above 25000 using manual method
//		List<Product> obj2=new ArrayList<Product>();
//		for(Product pro:getProducts()) {
//			if(pro.getPrice()>25000) {
//				obj2.add(pro);
//			}
//		}
//		for(Product pro:obj2) {
//			System.out.println(pro);
//		}
	}
	private static List<Product> getProducts(){
		List<Product> productlist=new ArrayList<Product>();
		productlist.add(new Product(1, "Pavilon1", 50000));
		productlist.add(new Product(2, "Pavilon2", 80000));
		productlist.add(new Product(3, "Pavilon3", 60000));
		productlist.add(new Product(4, "Pavilon4", 90000));
		productlist.add(new Product(5, "Pavilon5", 20000));
		return productlist;
	}
 }

class Product{
	private int id;
	private String name;
	private float price;
	
	
	//constructorts
	public Product(int id, String name, float price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	//getters and settweras
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	// to string
	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
	
	
}
