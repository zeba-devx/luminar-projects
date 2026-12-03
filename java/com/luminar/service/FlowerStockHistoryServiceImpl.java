/**
 * @author zeba
 * @purpose FlowerStockHistoryService Implementation 
 * @since 2026
 */
package com.luminar.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.luminar.entity.FlowerStockHistory;
import com.luminar.entity.StockDetail;
import com.luminar.repository.FlowerStockHistoryRepository;
import com.luminar.repository.StockDetailsRepository;

import jakarta.transaction.Transactional;

@Service
public class FlowerStockHistoryServiceImpl implements FlowerStockHistoryService {
	private final FlowerStockHistoryRepository flowerStockHistoryRepository;
	private final StockDetailsRepository stockDetailsRepository;

	public FlowerStockHistoryServiceImpl(FlowerStockHistoryRepository flowerStockHistoryRepository,StockDetailsRepository stockDetailsRepository) {
		this.flowerStockHistoryRepository = flowerStockHistoryRepository;
		this.stockDetailsRepository = stockDetailsRepository;
	}


	@Override
	@Transactional
	public void saveStockDetails(FlowerStockHistory flowerStockHistory) {
		Double addedStock;
		
		 StockDetail existingStock = stockDetailsRepository.findByFlowerFlowerId(flowerStockHistory.getFlower().getFlowerId());
		 addedStock=flowerStockHistory.getStockOnDate()+existingStock.getStockQty();
		 existingStock.setStockQty(addedStock);
		 
		 stockDetailsRepository.save(existingStock);
		 flowerStockHistory.setStockOnDate(addedStock);
		 flowerStockHistoryRepository.save(flowerStockHistory);
	}


	@Override
	public List<FlowerStockHistory> getStockHistoryById(Long flowerId) {
		return flowerStockHistoryRepository.findAllByFlowerFlowerIdOrderByStockDateDescHistoryIdDesc(flowerId);
	}

}
