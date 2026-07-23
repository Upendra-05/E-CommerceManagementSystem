package mypackage.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.entity.Category;
import mypackage.repo.CategoryRepo;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    public Category addCategory(Category category)
    {
        return categoryRepo.save(category);
    }

    public List<Category> getAllCategories() 
    {
        return categoryRepo.findAll();
    }

    public Category getCategoryById(Long id) 
    {
        return categoryRepo.findById(id).orElse(null);
    }

    public Category updateCategory(Category category) 
    {
        return categoryRepo.save(category);
    }

    public void deleteCategory(Long id) 
    {
        categoryRepo.deleteById(id);
    }
}