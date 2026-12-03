/**
 * @author zeba
 * @purpose FlowerRateHistory Entity
 * @since 2026
 */
package com.luminar.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "flower_rate_history")
public class FlowerRateHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "flower_rate_id")
	private Long rateId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "flower_id", nullable = false)
	private Flower flower;

	@Column(name = "date_flower_rate")
	private LocalDate rateDate;

	@Column(name = "flower_rate")
	private Double flowerRate;

	public FlowerRateHistory() {

	}

	public Long getRateId() {
		return rateId;
	}

	public void setRateId(Long rateId) {
		this.rateId = rateId;
	}

	public Flower getFlower() {
		return flower;
	}

	public void setFlower(Flower flower) {
		this.flower = flower;
	}

	public LocalDate getRateDate() {
		return rateDate;
	}

	public void setRateDate(LocalDate rateDate) {
		this.rateDate = rateDate;
	}

	public Double getFlowerRate() {
		return flowerRate;
	}

	public void setFlowerRate(Double flowerRate) {
		this.flowerRate = flowerRate;
	}

}
