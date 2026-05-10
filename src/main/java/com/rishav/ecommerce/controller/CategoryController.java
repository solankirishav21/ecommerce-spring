package com.rishav.ecommerce.controller;

import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Category;
import com.rishav.ecommerce.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/")
public class CategoryController {

    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/category")
    public Category saveCategory(@Valid @RequestBody Category category) {
        return categoryService.saveCategory(category);
    }

    @GetMapping("/categories")
    public List<Category> getCategories() {
        return categoryService.getCategories();
    }

    @GetMapping("/category/{id}")
    public Category getCategoryById(@PathVariable("id") Long id) throws CustomerNotFoundException {
        return categoryService.getCategoryById(id);
    }

    @PutMapping("/category/{id}")
    public Category updateCategoryDetails(@PathVariable("id") Long id,
                                          @Valid @RequestBody Category category)throws CustomerNotFoundException{
        return categoryService.updateCategoryDetails(id, category);
    }

    @DeleteMapping("/category/{id}")
    public String deleteCategory(@PathVariable("id") Long id){
        categoryService.deleteCategory(id);
        return "Category deleted successfully";
    }

}
