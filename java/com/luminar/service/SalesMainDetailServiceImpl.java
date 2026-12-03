/**
 * @author zeba
 * @purpose SalesMainDetailService Implementation 
 * @since 2026
 */
package com.luminar.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.luminar.entity.Customer;
import com.luminar.entity.Flower;
import com.luminar.entity.FlowerRateHistory;
import com.luminar.entity.FlowerStockHistory;
import com.luminar.entity.SaleItemDetail;
import com.luminar.entity.SalesMainDetail;
import com.luminar.entity.StockDetail;
import com.luminar.repository.CustomerRepository;
import com.luminar.repository.FlowerRateHistoryRepository;
import com.luminar.repository.FlowerRepository;
import com.luminar.repository.FlowerStockHistoryRepository;
import com.luminar.repository.PaymentRepository;
import com.luminar.repository.SaleItemDetailRepository;
import com.luminar.repository.SalesMainDetailRepository;
import com.luminar.repository.StockDetailsRepository;

import jakarta.transaction.Transactional;

@Service
public class SalesMainDetailServiceImpl implements SalesMainDetailService {

	private final SalesMainDetailRepository salesMainDetailRepository;
	private final SaleItemDetailRepository salesItemDetailRepository;
	private final CustomerRepository customerRepository;
	private final FlowerRepository flowerRepository;
	private final FlowerRateHistoryRepository flowerRateHistoryRepository;
	private final StockDetailsRepository stockDetailsRepository;
	private final FlowerStockHistoryRepository flowerStockHistoryRepository;
	private final PaymentRepository paymentRepository;

	// Constructor Injection

	SalesMainDetailServiceImpl(SalesMainDetailRepository salesMainDetailRepository,
			SaleItemDetailRepository salesItemDetailRepository, CustomerRepository customerRepository,
			FlowerRepository flowerRepository, FlowerRateHistoryRepository flowerRateHistoryRepository,
			StockDetailsRepository stockDetailsRepository, FlowerStockHistoryRepository flowerStockHistoryRepository,
			PaymentRepository paymentRepository) {
		this.salesMainDetailRepository = salesMainDetailRepository;
		this.salesItemDetailRepository = salesItemDetailRepository;
		this.customerRepository = customerRepository;
		this.flowerRepository = flowerRepository;
		this.flowerRateHistoryRepository = flowerRateHistoryRepository;
		this.stockDetailsRepository = stockDetailsRepository;
		this.flowerStockHistoryRepository = flowerStockHistoryRepository;
		this.paymentRepository = paymentRepository;
	}

	// ===================================================================================================================================================
	/**
	 * Creates a new sales bill for a customer with the selected flowers.
	 *
	 * Fetches the customer details, generates a bill number, retrieves the
	 * applicable flower rates based on the sales date, and saves individual sale
	 * item details.
	 *
	 * Calculates the total bill amount, deducts the sold quantities from available
	 * stock, and records the updated stock balance in stock history.
	 *
	 * @param customerId unique ID of the customer
	 * @param salesDate  date of the sales transaction
	 * @param flowerId   list of selected flower IDs
	 * @param quantity   list of quantities corresponding to the selected flowers
	 * @return saved sales bill containing the generated bill number and total
	 *         amount
	 * @throws RuntimeException if the customer or flower is not found
	 * @throws RuntimeException if no applicable flower rate is found
	 * @throws RuntimeException if sufficient stock is not available
	 */
	@Override
	@Transactional
	public SalesMainDetail saveBill(Long customerId, LocalDate salesDate, List<Long> flowerId, List<Double> quantity) {

		Double totalAmount = 0.0;
		Customer customer = customerRepository.findById(customerId)
				.orElseThrow(() -> new RuntimeException("Customer not found"));

		// Create main bill
		SalesMainDetail sales = new SalesMainDetail();
		sales.setCustomer(customer);
		sales.setSalesDate(salesDate);
		sales.setTotalAmount(0.0);
		sales.setBillNo("TEMP"); // placeholder for the NOT NULL column
		sales = salesMainDetailRepository.save(sales); // insert, sales_id is generated
		sales.setBillNo(String.format("B%03d", sales.getSalesId())); // real bill number

		// Process each selected flower
		for (int i = 0; i < flowerId.size(); i++) {

			Long id = flowerId.get(i);
			Double qty = quantity.get(i);

			// Fetch flower
			Flower flower = flowerRepository.findById(id).orElseThrow(() -> new RuntimeException("Flower not found"));

			// Fetch applicable rate
			FlowerRateHistory rateHistory = flowerRateHistoryRepository
					.findFirstByFlower_FlowerIdAndFlower_ActiveTrueAndRateDateLessThanEqualOrderByRateDateDesc(id,
							salesDate)
					.orElseThrow(() -> new RuntimeException("Rate not found for " + flower.getFlowerName()));

			// Save sales item
			SaleItemDetail item = new SaleItemDetail();

			item.setSales(sales);
			item.setFlower(flower);
			item.setQuantity(qty);
			item.setFlowerRate(rateHistory.getFlowerRate());
			item.setRateDate(rateHistory.getRateDate());

			salesItemDetailRepository.save(item);

			// Calculate item amount
			Double itemAmount = qty * rateHistory.getFlowerRate();

			totalAmount += itemAmount;

			// Deduct stock
			StockDetail stock = stockDetailsRepository.findByFlowerFlowerId(id);

			if (stock == null || stock.getStockQty() == null || stock.getStockQty() < qty) {

				throw new RuntimeException("Insufficient stock for " + flower.getFlowerName());
			}

			Double remainingStock = stock.getStockQty() - qty;

			stock.setStockQty(remainingStock);

			stockDetailsRepository.save(stock);

			// Save stock history
			// Save stock history
			FlowerStockHistory history = new FlowerStockHistory();

			history.setFlower(flower);
			history.setStockDate(salesDate);
			history.setStockOnDate(remainingStock);

			flowerStockHistoryRepository.save(history);
			
		}

		// Update bill total
		sales.setTotalAmount(totalAmount);

		return salesMainDetailRepository.save(sales);
	}

	// ===================================================================================================================================================

	/**
	 * Retrieves all sales bill records from the database.
	 *
	 * @return list of all sales records
	 */
	@Override
	public List<SalesMainDetail> getAllSalesDetails() {
		return salesMainDetailRepository.findAll();
	}

	// ===================================================================================================================================================

	/**
	 * Retrieves a sales bill using its unique ID.
	 *
	 * @param saleId unique ID of the sales bill
	 * @return sales bill details matching the given ID
	 * @throws RuntimeException if the sales record is not found
	 */
	@Override
	public SalesMainDetail getSalesById(Long saleId) {
		return salesMainDetailRepository.findById(saleId)
				.orElseThrow(() -> new RuntimeException("sales record not found"));
	}

	// ===================================================================================================================================================

	/**
	 * Updates the details of an existing sales bill.
	 *
	 * @param salesId    unique ID of the sales bill to be updated
	 * @param customerId unique ID of the customer
	 * @param salesDate  updated sales date
	 * @param flowerId   list of flower IDs included in the bill
	 * @param quantity   list of updated quantities corresponding to the flowers
	 */
	@Override
	public void updateBill(Long salesId, Long customerId, LocalDate salesDate, List<Long> flowerId,
			List<Double> quantity) {

	}
	// ===================================================================================================================================================

	/**
	 * Deletes an unpaid bill and its associated sale items. Restores the stock
	 * quantities for each deleted sale item and records the updated stock in the
	 * stock history. Paid bills cannot be deleted.
	 *
	 * @param salesId unique ID of the bill to be deleted.
	 * @throws RuntimeException if the bill has already been paid.
	 */
	@Transactional
	@Override
	public void deleteBill(Long salesId) {

		// Check whether the bill is already paid
		boolean paid = paymentRepository.existsBySales_SalesId(salesId);

		if (paid) {
			throw new RuntimeException("Paid bills cannot be deleted");
		}

		// Fetch all sale items belonging to this bill
		SalesMainDetail sales = salesMainDetailRepository.findById(salesId)
				.orElseThrow(() -> new RuntimeException("Bill not found"));

		List<SaleItemDetail> itemDetails = salesItemDetailRepository.findAllBySales_SalesId(salesId);

		for (SaleItemDetail itemDetail : itemDetails) {

			StockDetail stockDetail = stockDetailsRepository.findByFlowerFlowerId(itemDetail.getFlower().getFlowerId());

			if (stockDetail == null) {
				throw new RuntimeException("Stock record not found");
			}

			// Restore the stock quantity
			Double quantity = stockDetail.getStockQty() + itemDetail.getQuantity();

			stockDetail.setStockQty(quantity);
			stockDetailsRepository.save(stockDetail);

			// Add stock history
			FlowerStockHistory flowerStockHistory = new FlowerStockHistory();

			flowerStockHistory.setFlower(itemDetail.getFlower());
			flowerStockHistory.setStockDate(LocalDate.now());
			flowerStockHistory.setStockOnDate(quantity);

			flowerStockHistoryRepository.save(flowerStockHistory);
			// Delete sale item
			salesItemDetailRepository.deleteById(itemDetail.getSalesItemId());
		}
		// Delete the bill
		salesMainDetailRepository.delete(sales);
	}

}
