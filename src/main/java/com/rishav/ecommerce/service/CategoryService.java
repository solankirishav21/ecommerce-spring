package com.rishav.ecommerce.service;

import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Category;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {
    public Category saveCategory(@Valid Category category);

    public List<Category> getCategories();

    public Category getCategoryById(Long id) throws CustomerNotFoundException;

    public Category updateCategoryDetails(Long id, @Valid Category category) throws CustomerNotFoundException;

    public void deleteCategory(Long id);
}
