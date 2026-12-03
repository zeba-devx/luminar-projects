package com.luminar.service;

import java.util.List;

import com.luminar.entity.FlowerStockHistory;

public interface FlowerStockHistoryService {

	public void saveStockDetails(FlowerStockHistory flowerStockHistory);
	
	public List<FlowerStockHistory> getStockHistoryById(Long flowerId);
	
}
