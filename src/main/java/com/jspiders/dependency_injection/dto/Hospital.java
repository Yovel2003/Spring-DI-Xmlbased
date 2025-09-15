package com.jspiders.dependency_injection.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hospital {

	private int HospitalId;
	private String name;
	private String address;
	private String type;
	private List<Doctor> doctor;
	public Hospital(List<Doctor> doctor) {
		super();
		this.doctor = doctor;
	}
	
}
