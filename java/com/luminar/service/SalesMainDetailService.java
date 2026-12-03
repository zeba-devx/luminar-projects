package com.luminar.service;

import java.time.LocalDate;
import java.util.List;

import com.luminar.entity.SalesMainDetail;

public interface SalesMainDetailService {

	public List<SalesMainDetail> getAllSalesDetails();

	public SalesMainDetail saveBill(Long customerId, LocalDate salesDate, List<Long> flowerId, List<Double> quantity);
	
	public SalesMainDetail getSalesById(Long saleId);
	
	public void updateBill(Long salesId,Long customerId,LocalDate salesDate,List<Long> flowerId,List<Double> quantity);
	
	public void deleteBill(Long salesId);

}
