package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.entity.Doctor;

public interface DoctorService {

	
	String saveDoctor(Doctor d);
	List<Doctor> getAllDoctors();
	Optional<Doctor> getDoctor(Integer id );
	void deleteDoctor(Integer id);
}
