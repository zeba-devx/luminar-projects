/**
 * @author zeba
 * @purpose SaleitemDetail Repository
 * @since 2026
 */
package com.luminar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.SaleItemDetail;

public interface SaleItemDetailRepository extends JpaRepository<SaleItemDetail, Long> {
 
	List<SaleItemDetail> findAllBySales_SalesId(Long salesId);
}
