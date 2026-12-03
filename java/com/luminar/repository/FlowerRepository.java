/**
 * @author zeba
 * @purpose Flower Repository
 * @since 2026
 */
package com.luminar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.luminar.entity.Flower;

public interface FlowerRepository extends JpaRepository<Flower, Long> {
	
	  @Query("SELECT f FROM Flower f WHERE f.active = true")
	    List<Flower> findActiveFlowers();


}
