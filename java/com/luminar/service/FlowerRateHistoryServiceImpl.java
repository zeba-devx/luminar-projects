/**
 * @author zeba
 * @purpose FlowerRateHistoryService Implementation 
 * @since 2026
 */
package com.luminar.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

import com.luminar.entity.Flower;
import com.luminar.entity.FlowerRateHistory;
import com.luminar.repository.FlowerRateHistoryRepository;
import com.luminar.repository.FlowerRepository;

@Service
public class FlowerRateHistoryServiceImpl implements FlowerRateHistoryService {

	private final FlowerRateHistoryRepository flowerRateHistoryRepository;
	private final FlowerRepository flowerRepository;

	// Constructor Injection
	public FlowerRateHistoryServiceImpl(FlowerRateHistoryRepository flowerRateHistoryRepository,
			FlowerRepository flowerRepository) {
		this.flowerRateHistoryRepository = flowerRateHistoryRepository;
		this.flowerRepository = flowerRepository;
	}

	// ===============================================================================================================================================
	/**
	 * Retrieves the latest flower rates for all flowers.
	 *
	 * @return List of FlowerRateHistory objects containing the latest flower rates.
	 */
	@Override
	public List<FlowerRateHistory> getAllFlowerDetails() {
		return flowerRateHistoryRepository.findLatestFlowerRates();
	}
	// ===============================================================================================================================================

	/**
	 * saves a new flower rate record to database
	 * 
	 * @param FlowerRateHistory object
	 * 
	 */
	@Override
	public void saveFlowerRate(FlowerRateHistory flowerRateHistory) {
		Long flowerId = flowerRateHistory.getFlower().getFlowerId();

		Flower flower = flowerRepository.findById(flowerId).orElseThrow(() -> new RuntimeException("Flower not found"));

		flowerRateHistory.setFlower(flower);

		flowerRateHistoryRepository.save(flowerRateHistory);
	}
	// ===============================================================================================================================================

	/**
	 * Retrieves the all flower rates with given flower id.
	 *
	 * @param flower id
	 * @return List of FlowerRateHistory objects with same flower id.
	 */
	@Override
	public List<FlowerRateHistory> getFlowerDetailsById(Long flowerId) {
		return flowerRateHistoryRepository.findFlowerById(flowerId);
	}
	// ===============================================================================================================================================

	/**
	 * Retrieves a flower rate history record using its ID.
	 *
	 * @param id unique ID of the flower rate history record.
	 * @return FlowerRateHistory object matching the given ID.
	 */
	@Override
	public FlowerRateHistory getFlowerRateById(Long id) {
		return flowerRateHistoryRepository.findById(id).orElseThrow(() -> new RuntimeException("rate not found"));
	}

	// ===============================================================================================================================================

	/**
	 * Updates the date and rate of an existing flower rate history record.
	 *
	 * @param flowerRate FlowerRateHistory object containing the updated rate
	 *                   details.
	 */
	@Override
	public void updateFlowerRate(FlowerRateHistory flowerRate) {

		FlowerRateHistory existingRate = flowerRateHistoryRepository.findById(flowerRate.getRateId())
				.orElseThrow(() -> new RuntimeException("Flower rate not found"));

		existingRate.setRateDate(flowerRate.getRateDate());

		existingRate.setFlowerRate(flowerRate.getFlowerRate());

		flowerRateHistoryRepository.save(existingRate);
	}

	// ===============================================================================================================================================

	/**
	 * Retrieves the latest flower rates applicable on or before the specified sales
	 * date.
	 *
	 * @param salesDate date for which the applicable flower rates are required.
	 * @return List of FlowerRateHistory objects containing the latest applicable
	 *         rates.
	 */
	@Override
	public List<FlowerRateHistory> getLatestFlowerRates(LocalDate salesDate) {
		return flowerRateHistoryRepository.findLatestFlowerRatesByDate(salesDate);
	}

}
