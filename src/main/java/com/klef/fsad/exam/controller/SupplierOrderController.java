package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.entity.SupplierOrder;

import com.klef.fsad.exam.service.SupplierOrderService;

@RestController
public class SupplierOrderController {

    
	@Autowired
	private SupplierOrderService service;
    
	@GetMapping("/")
	public String home()
	{
		return "FSAD SKILL EXAM";
		
	}
	@PostMapping("/add")
	public ResponseEntity<String> addsupplierorder( @RequestBody SupplierOrder so)
	{
		String output=service.addSupplierorder(so);
		return ResponseEntity.status(201).body(output);//201- created
	}
	@GetMapping("/displayall")
	public ResponseEntity<List<SupplierOrder>> displayall()
	{
		List<SupplierOrder> output=service.displayall();
		return ResponseEntity.ok().body(output);
	}
	
	
	

}
