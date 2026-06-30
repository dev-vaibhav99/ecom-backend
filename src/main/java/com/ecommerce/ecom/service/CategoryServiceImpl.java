package com.ecommerce.ecom.service;

import com.ecommerce.ecom.model.Category;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private List<Category> categories = new ArrayList<>();

    public List<Category> getAllCategories() {
        return categories;
    }

    public String addCategory(@RequestBody Category category) {
        category.setCategoryId(categories.size() + 1L);
        categories.add(category);
        return "Category Added Successfully!";
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Category category = categories.stream().filter(c -> c.getCategoryId().equals(categoryId)).findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource Not Found"));
        boolean removed = categories.remove(category);
        return removed ? "Category Deleted Successfully!" : "Category not found!";
    }

    @Override
    public String upadateCategory(Long categoryId, Category category) {
        Category existing = categories.stream().filter(c -> c.getCategoryId().equals(categoryId)).findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource Not Found"));
        existing.setCategoryName(category.getCategoryName());
        return "Category Updated Successfully!";
    }
}