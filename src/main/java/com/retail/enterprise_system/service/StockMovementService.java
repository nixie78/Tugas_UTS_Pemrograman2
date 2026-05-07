package com.retail.enterprise_system.service;

import com.retail.enterprise_system.model.Product;
import com.retail.enterprise_system.model.StockMovement;
import com.retail.enterprise_system.repository.ProductRepository;
import com.retail.enterprise_system.repository.StockMovementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockMovementService {

    @Autowired
    private StockMovementRepository stockMovementRepository;

    @Autowired
    private ProductRepository productRepository;

    // Simulasi stok masuk/keluar
    public StockMovement save(StockMovement movement) {
        movement.setMovementDate(LocalDateTime.now());

        // Update stok produk otomatis
        Product product = productRepository.findById(
                movement.getProduct().getId()).orElseThrow();

        if (movement.getType().equalsIgnoreCase("IN")) {
            product.setStock(product.getStock() + movement.getQuantity());
        } else if (movement.getType().equalsIgnoreCase("OUT")) {
            product.setStock(product.getStock() - movement.getQuantity());
        }

        productRepository.save(product);
        return stockMovementRepository.save(movement);
    }

    public List<StockMovement> getByProduct(Long productId) {
        return stockMovementRepository.findByProductId(productId);
    }

    public List<StockMovement> getAll() {
        return stockMovementRepository.findAll();
    }
}