package com.jspiders.dependency_injection.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {
	private int regno;
	private String brand;
	private String color;
	private int price;
	private Engine engine;
	
	public Car(Engine engine) {
		super();
		this.engine = engine;
	}
	

}
