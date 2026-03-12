package com.example.demo.cache;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.entity.Doctor;

@Component
public class DoctorCache {

	
	List<Doctor> d= new ArrayList<>();
								
	
	public void  storeData(Doctor doctor) {
		
		d.add(doctor);
		
		
	}
	 
	 
	public String  checkData(int name ){
		for(Doctor  doctor:d)
		{
		
		}
		
		return null;
		 
	 }
	 
	 
	public String  getData(int name){
		return null;
		 
	 }
	
}
