/**
 * @author zeba
 * @purpose ReportService Implementation 
 * @since 2026
 */
package com.luminar.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.luminar.entity.FlowerRateHistory;
import com.luminar.entity.Payment;
import com.luminar.entity.SalesMainDetail;
import com.luminar.entity.StockDetail;
import com.luminar.repository.FlowerRateHistoryRepository;
import com.luminar.repository.PaymentRepository;
import com.luminar.repository.SalesMainDetailRepository;
import com.luminar.repository.StockDetailsRepository;

@Service
public class ReportServiceImpl implements ReportService {

	private SalesMainDetailRepository mainDetailRepository;
	private final PaymentRepository paymentRepository;
	private final StockDetailsRepository stockDetailRepository;
	private final FlowerRateHistoryRepository flowerRateHistoryRepository;

	// Constructor Injection
	
	public ReportServiceImpl(SalesMainDetailRepository mainDetailRepository, PaymentRepository paymentRepository,
			StockDetailsRepository stockDetailRepository, FlowerRateHistoryRepository flowerRateHistoryRepository) {
		this.mainDetailRepository = mainDetailRepository;
		this.paymentRepository = paymentRepository;
		this.stockDetailRepository = stockDetailRepository;
		this.flowerRateHistoryRepository = flowerRateHistoryRepository;
	}
	//=============================================================================================================================
	/**
	 * Retrieves sales records within the specified date range.
	 *
	 * @param fromDate starting date of the sales report
	 * @param toDate ending date of the sales report
	 * @return list of sales records between the given dates
	 */
	
	@Override
	public List<SalesMainDetail> getSalesReport(LocalDate fromDate, LocalDate toDate) {

		return mainDetailRepository.findBySalesDateBetween(fromDate, toDate);
	}
	//=============================================================================================================================

	/**
	 * Calculates the total sales amount from the given sales records.
	 *
	 * @param sales list of sales records
	 * @return total sales amount
	 */

	public Double getTotalSales(List<SalesMainDetail> sales) {

		Double total = 0.0;
		for (SalesMainDetail sale : sales) {
			total += sale.getTotalAmount();
		}
		return total;
	}
	
	//=============================================================================================================================

	/**
	 * Retrieves all payment records from the database.
	 *
	 * @return list of all payment records
	 */
	@Override
	public List<Payment> getPaymentReport() {
		return paymentRepository.findAll();
	}
	
	//=============================================================================================================================

	/**
	 * Calculates the total payment amount from the given payment records
	 * using their associated sales bill amounts.
	 *
	 * @param payments list of payment records
	 * @return total payment amount
	 */
	@Override
	public Double getTotalPaymentAmount(List<Payment> payments) {

		Double total = 0.0;
		for (Payment payment : payments) {
			total += payment.getSales().getTotalAmount();
		}
		return total;
	}

	//=============================================================================================================================

	/**
	 * Retrieves the current stock details of all flowers.
	 *
	 * @return list of stock details
	 */

	@Override
	public List<StockDetail> getStockReport() {
		return stockDetailRepository.findAll();
	}

	//=============================================================================================================================

	/**
	 * Retrieves all flower rate history records from the database.
	 *
	 * @return list of flower rate history records
	 */
	@Override
	public List<FlowerRateHistory> getFlowerRateReport() {
		return flowerRateHistoryRepository.findAll();
	}

}
