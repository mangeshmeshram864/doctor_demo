package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Doctor;
import com.example.demo.service.DoctorService;

@RestController
public class DoctorController {

	@Autowired
	DoctorService ds;

	@PostMapping("addDoctor")
	ResponseEntity saveDoctor(@RequestBody Doctor d) {

//		ds.saveDoctor(d);

		return new ResponseEntity(ds.saveDoctor(d),HttpStatus.CREATED);

	}

	@GetMapping("doctors")
	ResponseEntity allDoctor() {
		return new ResponseEntity(ds.getAllDoctors(), HttpStatus.OK);
	}

	@GetMapping("doctor/{id}")
	public ResponseEntity<Doctor> getDoctor(@PathVariable Integer id) {

		Optional<Doctor> o = ds.getDoctor(id);

		if (o.isPresent()) {
			return ResponseEntity.ok(o.get());
		} else {
			return new ResponseEntity(HttpStatus.NO_CONTENT);
		}
	}
	@DeleteMapping("deleteDoctor/{id}")
	public ResponseEntity<String> deleteDoctor(@PathVariable Integer id) {

	    Optional<Doctor> o = ds.getDoctor(id);

	    if (o.isPresent()) {
	        ds.deleteDoctor(id);
	        return ResponseEntity
	                .status(HttpStatus.OK)
	                .body("Doctor deleted successfully");
	    } else {
	        return ResponseEntity
	                .status(HttpStatus.NOT_FOUND)
	                .body("Doctor not found");
	    }
	}

}
