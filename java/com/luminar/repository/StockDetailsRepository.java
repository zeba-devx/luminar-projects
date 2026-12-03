/**
 * @author zeba
 * @purpose StockDetails Repository
 * @since 2026
 */
package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.luminar.entity.StockDetail;

public interface StockDetailsRepository extends JpaRepository<StockDetail, Long> {

	StockDetail findByFlowerFlowerId(Long flowerId);
	
	@Query("SELECT s FROM StockDetail s WHERE s.flower.flowerId = :id")
	StockDetail findForUpdate(@Param("id") Long id);
	
}
