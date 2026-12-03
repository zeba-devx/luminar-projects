/**
 * @author zeba
 * @purpose SaleItemDetail Entity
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
@Table(name = "sales_item_details")
public class SaleItemDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "sales_item_id")
	private Long salesItemId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "sales_id", nullable = false)
	private SalesMainDetail sales;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "flower_id", nullable = false)
	private Flower flower;

	@Column(name = "quantity", nullable = false)
	private Double quantity;

	@Column(name = "flower_rate", nullable = false)
	private Double flowerRate;

	@Column(name = "rate_date", nullable = false)
	private LocalDate rateDate;

	public SaleItemDetail() {

	}

	public Long getSalesItemId() {
		return salesItemId;
	}

	public void setSalesItemId(Long salesItemId) {
		this.salesItemId = salesItemId;
	}

	public SalesMainDetail getSales() {
		return sales;
	}

	public void setSales(SalesMainDetail sales) {
		this.sales = sales;
	}

	public Flower getFlower() {
		return flower;
	}

	public void setFlower(Flower flower) {
		this.flower = flower;
	}

	public Double getQuantity() {
		return quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

	public Double getFlowerRate() {
		return flowerRate;
	}

	public void setFlowerRate(Double flowerRate) {
		this.flowerRate = flowerRate;
	}

	public LocalDate getRateDate() {
		return rateDate;
	}

	public void setRateDate(LocalDate rateDate) {
		this.rateDate = rateDate;
	}

}
