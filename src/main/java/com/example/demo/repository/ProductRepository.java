package com.example.demo.repository;

import com.example.demo.dto.ProductStats;
import com.example.demo.entity.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("select new com.example.demo.dto.ProductStats(p.category, avg(p.price)) from Product p group by p.category")
    List<ProductStats> findAveragePriceByCategory();
}
