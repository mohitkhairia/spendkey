package com.shopapp.service;

import com.shopapp.entity.Category;
import com.shopapp.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getFullCategoryTree() {
        List<Category> roots = categoryRepository.findByParentIsNull();
        for (Category root : roots) {
            populateChildren(root);
        }
        return roots;
    }

    private void populateChildren(Category parent) {
        List<Category> children = categoryRepository.findByParent(parent);
        parent.setChildren(children);
        for (Category child : children) {
            populateChildren(child);
        }
    }
}
