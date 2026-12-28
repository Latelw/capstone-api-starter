package org.yearup.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }


    public List<Category> getAllCategories()
    { // get all categories
         return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    { // get category by id
        return categoryRepository.findById(categoryId).orElse(null);
    }

    public Category create(Category category)
    {
        category.setCategoryId(0);
        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category)
    {

        Category updated = categoryRepository.findById(categoryId).orElse(null);

        if (updated == null) {
            return null; }

        updated.setName(category.getName());
        updated.setDescription(category.getDescription());
        return categoryRepository.save(updated);
    }

    public void delete(int categoryId)
    {
        // delete category
        categoryRepository.deleteById(categoryId);
    }
}
