/**
 * @author zeba
 * @purpose SalesMainDetail Repository
 * @since 2026
 */
package com.luminar.repository;



import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.SalesMainDetail;

public interface SalesMainDetailRepository extends JpaRepository<SalesMainDetail, Long> {

	List<SalesMainDetail> findBySalesDateBetween(
	        LocalDate fromDate, LocalDate toDate);
}
