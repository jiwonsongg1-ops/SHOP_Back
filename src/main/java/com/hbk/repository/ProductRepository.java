package com.hbk.repository;

import com.hbk.entity.Product;
import com.hbk.entity.NavMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional; // ✅ Optional 임포트 추가

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(NavMenu category);

    List<Product> findByCategory_Id(Long categoryId);

    // ✅ slug 기반 조회를 위한 메서드 추가
    Optional<Product> findBySlug(String slug);
}