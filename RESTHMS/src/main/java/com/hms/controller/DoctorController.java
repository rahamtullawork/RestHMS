package com.hms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.entity.Doctor;
import com.hms.service.DoctorService;

@RestController
@RequestMapping("hms/api")
public class DoctorController {
	private DoctorService service;

	public DoctorController(DoctorService service) {
		super();
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<?> saveDoctor(@RequestBody Doctor doctor) {
		Doctor obj = service.saveDoctor(doctor);
		if (obj != null) {
			return new ResponseEntity<>("Doctor saved successfully......", HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>("Error in registering doctor.......", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping
	public ResponseEntity<?> fetchAllDoctors() {
		List<Doctor> docList = service.fetchAllDoctors();

		if (docList.isEmpty()) {
			return new ResponseEntity<>("No Data found", HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<>(docList, HttpStatus.FOUND);
		}
	}

	@GetMapping("{id}")
	public ResponseEntity<?> searchDoctor(@PathVariable Integer id) {
		Doctor doc = service.searchDoctor(id);

		if (doc.getId() != null) {
			return new ResponseEntity<>(doc, HttpStatus.FOUND);

		} else {
			return new ResponseEntity<>("No Data found", HttpStatus.NO_CONTENT);
		}
	}

	@PutMapping
	public ResponseEntity<?> updateDoctor(@RequestBody Doctor doctor) {
		Doctor doc = service.searchDoctor(doctor.getId());

		if (doc.getId() != null) {
			service.saveDoctor(doctor);
			return new ResponseEntity<>("Doctor updated successfully......", HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>("Error in updaing the doctor....", HttpStatus.BAD_REQUEST);
		}
	}

	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteDoctor(@PathVariable Integer id) {
		Doctor doc = service.searchDoctor(id);

		if (doc.getId() != null) {
			service.deleteDoctor(id);
			return new ResponseEntity<>("Deleted successfully.......", HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>("Invalid id.......", HttpStatus.BAD_REQUEST);
		}
	}

}
