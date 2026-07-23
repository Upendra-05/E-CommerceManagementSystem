package mypackage.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mypackage.entity.Category;
import mypackage.service.CategoryService;

@RestController
@RequestMapping("/categories")
public class CategoryController 
{
    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public Category addCategory(@RequestBody Category category) 
    {
        return categoryService.addCategory(category);
    }

    @GetMapping
    public List<Category> getAllCategories() 
    {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable Long id)
    {
        return categoryService.getCategoryById(id);
    }

    @PutMapping
    public Category updateCategory(@RequestBody Category category) 
    {
        return categoryService.updateCategory(category);
    }

    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id) 
    {
        categoryService.deleteCategory(id);
        return "Category Deleted Successfully";
    }
}