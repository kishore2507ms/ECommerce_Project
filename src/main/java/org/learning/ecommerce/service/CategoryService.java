package org.learning.ecommerce.service;



import org.learning.ecommerce.dto.CategoryDTO;
import org.learning.ecommerce.dto.CategoryResponse;
import org.learning.ecommerce.entities.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();

    CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
    CategoryDTO createCategory(CategoryDTO categoryDTO);

    CategoryDTO deleteCategory(Long categoryId);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}
