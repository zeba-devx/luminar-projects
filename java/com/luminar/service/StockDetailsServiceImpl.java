/**
 * @author zeba
 * @purpose StockDetailsService Implementation 
 * @since 2026
 */
package com.luminar.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.luminar.entity.FlowerStockHistory;
import com.luminar.entity.StockDetail;
import com.luminar.repository.FlowerStockHistoryRepository;
import com.luminar.repository.StockDetailsRepository;

import jakarta.transaction.Transactional;

@Service
public class StockDetailsServiceImpl implements StockDetailsService {

	private final StockDetailsRepository stockDetailsRepository;
	private final FlowerStockHistoryRepository flowerStockHistoryRepository;

	public StockDetailsServiceImpl(StockDetailsRepository stockDetailsRepository,
			FlowerStockHistoryRepository flowerStockHistoryRepository) {
		this.stockDetailsRepository = stockDetailsRepository;
		this.flowerStockHistoryRepository = flowerStockHistoryRepository;
	}

	//===================================================================================================================================
	/**
	 * Retrieves the stock details of all flowers from the database.
	 *
	 * @return list of stock details for all flowers
	 */
	@Override
	public List<StockDetail> getAllStockDetails() {
		return stockDetailsRepository.findAll();
	}

	//===================================================================================================================================

	/**
	 * Retrieves the stock details associated with a particular flower.
	 *
	 * @param flowerId unique ID of the flower
	 * @return stock details associated with the given flower ID
	 */


	@Override
	public StockDetail getStockById(Long flowerId) {
		return stockDetailsRepository.findByFlowerFlowerId(flowerId);
	}

	//===================================================================================================================================

	/**
	 * Updates the available stock quantity of an existing flower.
	 *
	 * Validates the new stock quantity, updates the current stock balance, and
	 * creates a stock history record with the updated quantity and current date.
	 *
	 * @param stock StockDetail object containing the stock ID and updated quantity
	 * @throws RuntimeException         if the stock record is not found
	 * @throws IllegalArgumentException if the stock quantity is null or negative
	 */

	@Override
	@Transactional
	public void updateStockDetails(StockDetail stock) {

		StockDetail existingStock = stockDetailsRepository.findById(stock.getStockId())
				.orElseThrow(() -> new RuntimeException("Stock not found"));
		
		if (stock.getStockQty() == null || !Double.isFinite(stock.getStockQty()) || stock.getStockQty() < 0) {
			throw new IllegalArgumentException("Stock quantity cannot be negative");
		}

		// Update current available stock
		existingStock.setStockQty(stock.getStockQty());

		stockDetailsRepository.save(existingStock);

		// Create a new stock history record
		FlowerStockHistory history = new FlowerStockHistory();

		history.setFlower(existingStock.getFlower());
		history.setStockDate(LocalDate.now());
		history.setStockOnDate(stock.getStockQty());

		flowerStockHistoryRepository.save(history);
	}

}
