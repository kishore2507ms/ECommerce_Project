package org.learning.ecommerce.repo;

import org.learning.ecommerce.entities.Category;
import org.learning.ecommerce.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    Page<Product> findByCategoryOrderByPriceAsc(Category category, Pageable pageDetails);


    Page<Product> findByProductNameLikeIgnoreCase(String keyword, Pageable pageDetails);
}
