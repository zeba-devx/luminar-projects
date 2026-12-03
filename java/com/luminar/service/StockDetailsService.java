package com.luminar.service;

import java.util.List;

import com.luminar.entity.StockDetail;

public interface StockDetailsService {

	public List<StockDetail> getAllStockDetails();
	
	public StockDetail getStockById(Long flowerId);
	
	public void updateStockDetails(StockDetail stock);
}
