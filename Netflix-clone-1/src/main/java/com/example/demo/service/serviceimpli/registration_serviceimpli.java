package com.example.demo.service.serviceimpli;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.registration;
import com.example.demo.repository.registration_repository;
import com.example.demo.service.registration_service;
@Service
public class registration_serviceimpli implements registration_service {
	final registration_repository repo;

	registration_serviceimpli(registration_repository repo) {
		this.repo = repo;
	}

	@Override
	public String registration(com.example.demo.models.registration r) {
		repo.save(r);
		return "Successfully inserted";
	}

	@Override
	public String registrations(List<com.example.demo.models.registration> rs) {
		repo.saveAll(rs);
		return "Successfully inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully deleted" + id;
	}

	@Override
	public String deletebyemail(String email) {
		repo.deleteByEmail(email);
		return "Successfully deleted" + email;
	}

	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Successfully Deleted"+ mobilenumber;
	}

	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "successfully deleted" + username;
	}

	@Override
	public Optional<registration> registrationdatabyid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyemail(String email) {
		
		return repo.findByEmail(email);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyusername(String username) {
		
		return repo.findByUsername(username);
	}

	@Override
	public com.example.demo.models.registration registrationdatabymobilenumber(Long mobilenumber) {
		
		return repo.findByMobilenumber(mobilenumber);
	}
	@Override
	public List<registration> getalldetails(){
		return repo.findAll();
	}

}
