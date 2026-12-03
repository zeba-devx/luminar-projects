/**
 * @author zeba
 * @purpose Payment Repository
 * @since 2026
 */
package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

	 Payment findBySalesSalesId(Long salesId);
	 
	 boolean existsBySales_SalesId(Long salesId);
}
