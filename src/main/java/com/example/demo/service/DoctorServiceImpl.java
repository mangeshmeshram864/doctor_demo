package com.example.demo.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Doctor;
import com.example.demo.repo.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {

	@Autowired
	DoctorRepository dr;
	
	@Override
	public String saveDoctor(Doctor d) {
		// TODO Auto-generated method stub
		dr.save(d);
		
		return "Doctor saved";
	}

	@Override
	public List<Doctor> getAllDoctors() {
		// TODO Auto-generated method stub
		
		Set<Doctor> s= new HashSet<>(dr.findAll());
		
		return new ArrayList<>(s) ;
	}

	@Override
	public Optional<Doctor> getDoctor(Integer id) {
		// TODO Auto-generated method stub
		return dr.findById(id);
	}

	@Override
	public void deleteDoctor(Integer id) {
		// TODO Auto-generated method stub
		dr.deleteById(id);
		
	}
	
	

}
