/**
 * @author zeba
 * @purpose FlowerRateHistory Repository
 * @since 2026
 */
package com.luminar.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.luminar.entity.FlowerRateHistory;

public interface FlowerRateHistoryRepository extends JpaRepository<FlowerRateHistory, Long>{
	
	@Query("""
		    SELECT h FROM FlowerRateHistory h
		    WHERE h.rateDate = (
		        SELECT MAX(h2.rateDate)
		        FROM FlowerRateHistory h2
		        WHERE h2.flower.flowerId = h.flower.flowerId
		    )
		""")
		List<FlowerRateHistory> findLatestFlowerRates();
	
	//=======================================================================================================================================
	
	@Query("SELECT i FROM FlowerRateHistory i WHERE  i.flower.flowerId = :flowerId ORDER BY i.rateDate DESC")
	List<FlowerRateHistory> findFlowerById(@Param("flowerId")Long flowerId);

	//=======================================================================================================================================

	
	@Query("""
		    SELECT h FROM FlowerRateHistory h
		    WHERE h.flower.active = true
		    AND h.rateDate <= :salesDate
		    AND h.rateDate = (
		        SELECT MAX(h2.rateDate)
		        FROM FlowerRateHistory h2
		        WHERE h2.flower.flowerId = h.flower.flowerId
		        AND h2.rateDate <= :salesDate
		    )
		""")
		List<FlowerRateHistory> findLatestFlowerRatesByDate(
		        @Param("salesDate") LocalDate salesDate);
	
	//=======================================================================================================================================

	Optional<FlowerRateHistory>
	findFirstByFlower_FlowerIdAndFlower_ActiveTrueAndRateDateLessThanEqualOrderByRateDateDesc(
	        Long flowerId, LocalDate salesDate);
	
}
