package com.retail.enterprise_system.controller;

import com.retail.enterprise_system.model.Product;
import com.retail.enterprise_system.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // Tampilkan semua produk
    @GetMapping
    public List<Product> getAll() {
        return productService.getAll();
    }

    // Tambah produk
    @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.save(product);
    }

    // Update produk
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product details) {
        return productService.getById(id)
                .map(p -> {
                    p.setName(details.getName());
                    p.setDescription(details.getDescription());
                    p.setPrice(details.getPrice());
                    p.setStock(details.getStock());
                    return ResponseEntity.ok(productService.save(p));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Hapus produk
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return productService.getById(id)
                .map(p -> {
                    productService.delete(id);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Cari produk
    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {
        return productService.search(name);
    }

    // Cek stok menipis
    @GetMapping("/low-stock")
    public List<Product> getLowStock() {
        return productService.getLowStock();
    }
}