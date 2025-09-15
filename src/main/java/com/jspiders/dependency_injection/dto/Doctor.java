package com.jspiders.dependency_injection.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Doctor {

	private int DoctorId;
	private String Doctorname;
	private String Email;
	private long contact;
	private List<String> qualification;
	
}
