package com.luminar.service;

import java.time.LocalDate;
import java.util.List;

import com.luminar.entity.FlowerRateHistory;
import com.luminar.entity.Payment;
import com.luminar.entity.SalesMainDetail;
import com.luminar.entity.StockDetail;

public interface ReportService {
	public List<SalesMainDetail> getSalesReport(LocalDate fromDate, LocalDate toDate);

	public Double getTotalSales(List<SalesMainDetail> sales);
	
	public List<Payment> getPaymentReport();

	public Double getTotalPaymentAmount(List<Payment> payments);
	
	public List<StockDetail> getStockReport();
	
	public List<FlowerRateHistory> getFlowerRateReport();
}
