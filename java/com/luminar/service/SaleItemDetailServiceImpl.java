/**
 * @author zeba
 * @purpose SaleItemDetailService Implementation 
 * @since 2026
 */
package com.luminar.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.luminar.entity.FlowerStockHistory;
import com.luminar.entity.SaleItemDetail;
import com.luminar.entity.SalesMainDetail;
import com.luminar.entity.StockDetail;
import com.luminar.repository.FlowerStockHistoryRepository;
import com.luminar.repository.PaymentRepository;
import com.luminar.repository.SaleItemDetailRepository;
import com.luminar.repository.SalesMainDetailRepository;
import com.luminar.repository.StockDetailsRepository;

import jakarta.transaction.Transactional;

@Service
public class SaleItemDetailServiceImpl implements SaleItemDetailService {

	private final SaleItemDetailRepository detailRepository;
	private final SalesMainDetailRepository mainDetailRepository;
	private final StockDetailsRepository stockDetailsRepository;
	private final FlowerStockHistoryRepository flowerStockHistoryRepository;
	private final PaymentRepository paymentRepository;

	// Constructor Injection

	SaleItemDetailServiceImpl(SaleItemDetailRepository detailRepository, SalesMainDetailRepository mainDetailRepository,
			StockDetailsRepository stockDetailsRepository, FlowerStockHistoryRepository flowerStockHistoryRepository,
			PaymentRepository paymentRepository) {
		this.detailRepository = detailRepository;
		this.mainDetailRepository = mainDetailRepository;
		this.stockDetailsRepository = stockDetailsRepository;
		this.flowerStockHistoryRepository = flowerStockHistoryRepository;
		this.paymentRepository = paymentRepository;
	}

	// ===========================================================================================================================================
	/**
	 * Retrieves all sale item details associated with a particular sales bill.
	 *
	 * @param saleId unique ID of the sales bill
	 * @return list of sale item details belonging to the given sales bill
	 */

	@Override
	public List<SaleItemDetail> getAllSalesById(Long saleId) {
		return detailRepository.findAllBySales_SalesId(saleId);
	}

	// ===========================================================================================================================================

	/**
	 * Retrieves a sale item detail using its unique ID.
	 *
	 * @param saleItemId unique ID of the sale item
	 * @return sale item details matching the given ID
	 * @throws RuntimeException if the sale item is not found
	 */
	@Override
	public SaleItemDetail getSaleIemDetailsById(Long saleItemId) {
		return detailRepository.findById(saleItemId).orElseThrow(() -> new RuntimeException("Sale Item Not found"));

	}
	// ===========================================================================================================================================

	/**
	 * Updates the quantity of an existing sale item.
	 *
	 * Validates the new quantity, recalculates the sales bill total, adjusts the
	 * available flower stock based on the quantity difference, and records the
	 * updated stock balance in flower stock history.
	 *
	 * The existing flower rate is retained while recalculating the item amount.
	 *
	 * @param itemDetail sale item object containing the updated quantity, sales ID
	 *                   and flower details
	 * @throws RuntimeException if the sales details or sale item are not found
	 * @throws RuntimeException if the entered quantity is invalid
	 * @throws RuntimeException if the updated stock quantity becomes negative
	 */
	@Override
	@Transactional
	public void updateSaleItemDetails(SaleItemDetail itemDetail) {
		// Fetch the existing sale item first
		SaleItemDetail exiItemDetail =
		        detailRepository.findById(itemDetail.getSalesItemId())
		        .orElseThrow(() -> new RuntimeException("Sale Item Not found"));

		// Fetch the associated bill using the existing sale item
		SalesMainDetail salesMainDetail =
		        mainDetailRepository.findById(exiItemDetail.getSales().getSalesId())
		        .orElseThrow(() -> new RuntimeException("Sales Details Not Found"));
		
		if (paymentRepository.existsBySales_SalesId(salesMainDetail.getSalesId())) {
		    throw new RuntimeException("Cannot edit items in a paid bill");
		}

		Double oldQuantity = exiItemDetail.getQuantity();
		Double newQuantity = itemDetail.getQuantity();

		if (newQuantity == null || !Double.isFinite(newQuantity) || newQuantity <= 0) {
			throw new RuntimeException("Enter a valid quantity");
		}

		// updating amount
		Double amount = exiItemDetail.getFlowerRate() * exiItemDetail.getQuantity();
		Double totalAmt = salesMainDetail.getTotalAmount();
		totalAmt -= amount;
		Double newAmount = exiItemDetail.getFlowerRate() * itemDetail.getQuantity();
		totalAmt += newAmount;

		salesMainDetail.setTotalAmount(totalAmt);

		// updating quantity

		Double stockDifference = oldQuantity - newQuantity;

		StockDetail stockDetail = stockDetailsRepository.findByFlowerFlowerId(exiItemDetail.getFlower().getFlowerId());

		Double updatedStock = stockDetail.getStockQty() + stockDifference;

		if (updatedStock < 0) {
			throw new RuntimeException("Insufficient stock");
		}

		stockDetail.setStockQty(updatedStock);

		// Update flower stock history

		FlowerStockHistory history = new FlowerStockHistory();

		history.setFlower(exiItemDetail.getFlower());
		history.setStockDate(LocalDate.now());
		history.setStockOnDate(updatedStock);

		flowerStockHistoryRepository.save(history);

		exiItemDetail.setQuantity(newQuantity);

		// saving the updates

		mainDetailRepository.save(salesMainDetail);
		stockDetailsRepository.save(stockDetail);
		detailRepository.save(exiItemDetail);

	}
	// ===========================================================================================================================================

	/**
	 * Deletes an existing sale item from a sales bill.
	 *
	 * Before deletion, checks whether the bill contains more than one item.
	 * Recalculates the bill total, restores the deleted item's quantity to the
	 * available flower stock, and records the updated stock balance in flower stock
	 * history.
	 *
	 * The last item in a sales bill cannot be deleted.
	 *
	 * @param saleItemId unique ID of the sale item to be deleted
	 * @throws RuntimeException if the sale item or sales details are not found
	 * @throws RuntimeException if an attempt is made to delete the last item from a
	 *                          bill
	 */

	@Override
	@Transactional
	public void deleteSaleItem(Long saleItemId) {
		SaleItemDetail itemDetail = detailRepository.findById(saleItemId)
				.orElseThrow(() -> new RuntimeException("Sale Item Not found"));

		SalesMainDetail mainDetail = mainDetailRepository.findById(itemDetail.getSales().getSalesId())
				.orElseThrow(() -> new RuntimeException("Sales Details Not Found"));

		List<SaleItemDetail> items = detailRepository.findAllBySales_SalesId(mainDetail.getSalesId());
		
		// Check whether the bill is already paid
		if (paymentRepository.existsBySales_SalesId(mainDetail.getSalesId())) {
		    throw new RuntimeException("Cannot delete items from a paid bill");
		}

		if (items.size() == 1) {
			throw new RuntimeException("Cannot delete the last item from a bill");
		}

		Double total = mainDetail.getTotalAmount();
		Double amount = itemDetail.getQuantity() * itemDetail.getFlowerRate();

		total -= amount;

		mainDetail.setTotalAmount(total);
		mainDetailRepository.save(mainDetail);

		// stock updation

		StockDetail stockDetail = stockDetailsRepository.findByFlowerFlowerId(itemDetail.getFlower().getFlowerId());

		Double stock = stockDetail.getStockQty();
		stock += itemDetail.getQuantity();

		stockDetail.setStockQty(stock);
		stockDetailsRepository.save(stockDetail);

		// flowerstockhistory

		FlowerStockHistory flowerStockHistory = new FlowerStockHistory();
		flowerStockHistory.setFlower(itemDetail.getFlower());
		flowerStockHistory.setStockOnDate(stock);
		flowerStockHistory.setStockDate(LocalDate.now());

		flowerStockHistoryRepository.save(flowerStockHistory);

		detailRepository.deleteById(saleItemId);
	}
	//=================================================================================================================================
	
	@Override
	public SaleItemDetail getSaleItemById(Long salesItemId) {
		 return detailRepository.findById(salesItemId)
		            .orElseThrow(() -> new RuntimeException("Sale Item Not Found"));
	}

}
