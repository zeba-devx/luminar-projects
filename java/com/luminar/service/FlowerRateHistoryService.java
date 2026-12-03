package com.luminar.service;

import java.time.LocalDate;
import java.util.List;

import com.luminar.entity.FlowerRateHistory;

public interface FlowerRateHistoryService {

	public List<FlowerRateHistory> getAllFlowerDetails();
	
	public void saveFlowerRate(FlowerRateHistory flowerRateHistory);
	
	public List<FlowerRateHistory> getFlowerDetailsById(Long flowerId);
	
	public FlowerRateHistory getFlowerRateById(Long id);

	public void updateFlowerRate(FlowerRateHistory flowerRate);
	
	public List<FlowerRateHistory> getLatestFlowerRates(LocalDate salesDate);
}
