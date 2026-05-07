package com.retail.enterprise_system.controller;

import com.retail.enterprise_system.model.StockMovement;
import com.retail.enterprise_system.service.StockMovementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/stock-movements")
public class StockMovementController {

    @Autowired
    private StockMovementService stockMovementService;

    // Tampilkan semua pergerakan stok
    @GetMapping
    public List<StockMovement> getAll() {
        return stockMovementService.getAll();
    }

    // Simulasi stok masuk/keluar
    @PostMapping
    public StockMovement create(@RequestBody StockMovement movement) {
        return stockMovementService.save(movement);
    }

    // Riwayat stok per produk
    @GetMapping("/product/{productId}")
    public List<StockMovement> getByProduct(@PathVariable Long productId) {
        return stockMovementService.getByProduct(productId);
    }
}