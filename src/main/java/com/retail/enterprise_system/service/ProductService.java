package com.retail.enterprise_system.service;

import com.retail.enterprise_system.model.Product;
import com.retail.enterprise_system.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Tampilkan semua produk
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Optional<Product> getById(Long id) {
        return productRepository.findById(id);
    }

    // Tambah produk
    public Product save(Product product) {
        return productRepository.save(product);
    }

    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    // Cari produk
    public List<Product> search(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // Cek stok menipis (stok < 10)
    public List<Product> getLowStock() {
        return productRepository.findByStockLessThan(10);
    }
}