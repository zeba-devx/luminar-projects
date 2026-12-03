package com.luminar.dto;

import java.time.LocalDate;

public class FlowerRateDTO {
	
	private Long flowerId;
	private LocalDate date;
	private Double flowerRate;
	
	public FlowerRateDTO() {
		
	}

	public Long getFlowerId() {
		return flowerId;
	}

	public void setFlowerId(Long flowerId) {
		this.flowerId = flowerId;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Double getFlowerRate() {
		return flowerRate;
	}

	public void setFlowerRate(Double flowerRate) {
		this.flowerRate = flowerRate;
	}
	

}
