package com.rishav.ecommerce.service;

import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Category;
import com.rishav.ecommerce.model.Customer;
import com.rishav.ecommerce.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{

    private CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoryById(Long id) throws CustomerNotFoundException {
        Optional<Category> category = categoryRepository.findById(id);
        
        if(!category.isPresent()){
            throw new CustomerNotFoundException("Category Not Found");
        }
        return category.get();
    }

    @Override
    public Category updateCategoryDetails(Long id, Category category) throws CustomerNotFoundException {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(()-> new CustomerNotFoundException("Category Not Found"));

        if(Objects.nonNull(category.getCategoryName())&&
                !"".equalsIgnoreCase(category.getCategoryName())){
            existingCategory.setCategoryName(category.getCategoryName());
        }
        if(Objects.nonNull(category.getProducts())){
            existingCategory.setProducts(category.getProducts());
        }

        return categoryRepository.save(existingCategory);
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

}
