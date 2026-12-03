/**
 * @author zeba
 * @purpose FlowerStockHistory Entity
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
@Table(name="flower_stock_history")
public class FlowerStockHistory {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="history_id")
	private Long historyId;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flower_id", nullable = false)
    private Flower flower;
	
	@Column(name="stock_date")
	private LocalDate stockDate;
	
	@Column(name="stock_on_date")
	private Double stockOnDate;
	
	public FlowerStockHistory() {
		
	}

	public Long getHistoryId() {
		return historyId;
	}

	public void setHistoryId(Long historyId) {
		this.historyId = historyId;
	}

	public Flower getFlower() {
		return flower;
	}

	public void setFlower(Flower flower) {
		this.flower = flower;
	}

	public LocalDate getStockDate() {
		return stockDate;
	}

	public void setStockDate(LocalDate stockDate) {
		this.stockDate = stockDate;
	}

	public Double getStockOnDate() {
		return stockOnDate;
	}

	public void setStockOnDate(Double stockOnDate) {
		this.stockOnDate = stockOnDate;
	}
	

}
