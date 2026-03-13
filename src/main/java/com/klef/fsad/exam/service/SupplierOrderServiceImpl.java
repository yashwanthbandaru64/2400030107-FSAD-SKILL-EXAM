package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderServiceImpl implements SupplierOrderService{
	@Autowired
	private SupplierOrderRepository repo;

	@Override
	public String addSupplierorder(SupplierOrder supplierorder) {
		repo.save(supplierorder);
		return "Added Successfully";
	}

	@Override
	public List<SupplierOrder> displayall() {
		return repo.findAll();
		}

}
