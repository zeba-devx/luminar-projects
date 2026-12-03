/**
 * @author zeba
 * @purpose Flower Entity
 * @since 2026
 */
package com.luminar.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "flowers")
public class Flower {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "flower_id")
	private Long flowerId;

	@Column(name = "flower_name")
	private String flowerName;

	@Column(name="active",nullable = false)
	private boolean active=true;
	
	public Flower() {

	}

	public Long getFlowerId() {
		return flowerId;
	}

	public void setFlowerId(Long flowerId) {
		this.flowerId = flowerId;
	}

	public String getFlowerName() {
		return flowerName;
	}

	public void setFlowerName(String flowerName) {
		this.flowerName = flowerName;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
	

}
