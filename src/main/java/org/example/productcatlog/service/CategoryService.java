package org.example.productcatlog.service;

import org.example.productcatlog.model.Category;
import org.example.productcatlog.repo.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {

    private CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository=categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();

    }
}
