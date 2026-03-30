package com.example.demo.repository;

import com.example.demo.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Tìm theo keyword trong tên sản phẩm (có phân trang & sort)
    Page<Product> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

    // Lọc theo category (có phân trang & sort)
    Page<Product> findByCategoryId(int categoryId, Pageable pageable);

    // Tìm theo keyword và category (có phân trang & sort)
    Page<Product> findByNameContainingIgnoreCaseAndCategoryId(String keyword, int categoryId, Pageable pageable);

    // Lấy tất cả có phân trang & sort
    Page<Product> findAll(Pageable pageable);
}
