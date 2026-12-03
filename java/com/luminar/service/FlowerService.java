package com.luminar.service;

import java.util.List;

import com.luminar.entity.Flower;

public interface FlowerService {

	public void saveFlowerDetails(Flower flower);
	
	public List<Flower> getAllFlowers();
	
	public List<Flower> getActiveFlowers();
	
	public Flower getFlowerById(Long flowerId);
	
	public void updateFlowerDetails(Flower flower);
	
	public void deleteFlowerById(Long flowerId);
	
	public void activateFlowerById(Long flowerId);
}
