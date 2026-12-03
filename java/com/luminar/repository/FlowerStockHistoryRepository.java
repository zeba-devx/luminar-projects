/**
 * @author zeba
 * @purpose FlowerStockHistory Repository
 * @since 2026
 */
package com.luminar.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.FlowerStockHistory;

public interface FlowerStockHistoryRepository extends JpaRepository<FlowerStockHistory, Long> {

	List<FlowerStockHistory>
	findAllByFlowerFlowerIdOrderByStockDateDescHistoryIdDesc(Long flowerId);
	Optional<FlowerStockHistory> findFirstByFlowerFlowerIdAndStockDateOrderByHistoryIdDesc(
	        Long flowerId, LocalDate stockDate);
}
