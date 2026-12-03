package com.luminar.service;

import java.util.List;

import com.luminar.entity.SaleItemDetail;

public interface SaleItemDetailService {

	public List<SaleItemDetail> getAllSalesById(Long saleId);
	
	public SaleItemDetail getSaleIemDetailsById(Long saleItemId);
	
	public void updateSaleItemDetails(SaleItemDetail itemDetail);
	
	public void deleteSaleItem(Long saleItemId);
	
	SaleItemDetail getSaleItemById(Long salesItemId);
	
	
}
