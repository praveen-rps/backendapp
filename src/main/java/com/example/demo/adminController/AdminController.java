package com.example.demo.adminController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.adminModel.AdminModel;
import com.example.demo.adminRepository.AdminRepository;


@RestController
@RequestMapping("/api/v1/")
public class AdminController {
	
	
	@Autowired
	private AdminRepository repo;

	
	//get all 
	
	@GetMapping("/admin")
	public List <AdminModel> getAllAdmins(){
		return repo.findAll();
	}
}
