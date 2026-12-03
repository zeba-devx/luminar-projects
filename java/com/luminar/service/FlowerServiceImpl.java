/**
 * @author zeba
 * @purpose FlowerService Implementation 
 * @since 2026
 */
package com.luminar.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.luminar.entity.Flower;
import com.luminar.entity.StockDetail;
import com.luminar.repository.FlowerRepository;
import com.luminar.repository.StockDetailsRepository;

import jakarta.transaction.Transactional;

@Service
public class FlowerServiceImpl implements FlowerService {

	private final FlowerRepository flowerRepository;
	private final StockDetailsRepository stockDetailsRepository;

	public FlowerServiceImpl(FlowerRepository flowerRepository, StockDetailsRepository stockDetailsRepository) {
		this.flowerRepository = flowerRepository;
		this.stockDetailsRepository = stockDetailsRepository;
	}

	// ===============================================================================================================================
	/**
	 * Saves flower details and creates an initial stock record with a stock
	 * quantity of zero.
	 *
	 * @param flower flower details to be saved
	 */
	@Override
	@Transactional
	public void saveFlowerDetails(Flower flower) {
		flowerRepository.save(flower);

		StockDetail stockDetail = new StockDetail();
		stockDetail.setFlower(flower);
		stockDetail.setStockQty(0.0);
		stockDetailsRepository.save(stockDetail);

	}
	// ===============================================================================================================================

	/**
	 * Retrieves all flower records from the database.
	 *
	 * @return list of all flowers
	 */

	@Override
	public List<Flower> getAllFlowers() {
		return flowerRepository.findAll();
	}
	// ===============================================================================================================================

	/**
	 * Retrieves a flower using its unique ID.
	 *
	 * @param flowerId unique ID of the flower
	 * @return flower details matching the given ID
	 * @throws RuntimeException if the flower is not found
	 */

	@Override
	public Flower getFlowerById(Long flowerId) {
		return flowerRepository.findById(flowerId).orElseThrow(() -> new RuntimeException("flower not found"));
	}
	// ===============================================================================================================================

	/**
	 * Updates the name of an existing flower.
	 *
	 * @param flower flower object containing the updated details
	 * @throws RuntimeException if the flower is not found
	 */

	@Override
	public void updateFlowerDetails(Flower flower) {
		Flower updateFlower = flowerRepository.findById(flower.getFlowerId())
				.orElseThrow(() -> new RuntimeException("flower not found"));
		updateFlower.setFlowerName(flower.getFlowerName());
		flowerRepository.save(updateFlower);
	}
	// ===============================================================================================================================

	/**
	 * Performs a soft delete by marking the flower as inactive. The flower record
	 * is retained in the database.
	 *
	 * @param flowerId unique ID of the flower to be deactivated
	 * @throws RuntimeException if the flower is not found
	 */
	@Override
	public void deleteFlowerById(Long flowerId) {
		Flower flower = flowerRepository.findById(flowerId).orElseThrow(() -> new RuntimeException("Flower not found"));

		flower.setActive(false);

		flowerRepository.save(flower);

	}

	// ===============================================================================================================================
	/**
	 * Retrieves only the active flower records.
	 *
	 * @return list of active flowers
	 */
	@Override
	public List<Flower> getActiveFlowers() {
		return flowerRepository.findActiveFlowers();
	}
	// ===============================================================================================================================

	/**
	 * Reactivates an inactive flower by setting its active status to true.
	 *
	 * @param flowerId unique ID of the flower to be activated
	 * @throws RuntimeException if the flower is not found
	 */
	@Override
	public void activateFlowerById(Long flowerId) {
		Flower flower = flowerRepository.findById(flowerId).orElseThrow(() -> new RuntimeException("Flower not found"));

		flower.setActive(true);

		flowerRepository.save(flower);
	}

}
