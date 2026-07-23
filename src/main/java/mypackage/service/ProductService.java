package mypackage.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.entity.Product;
import mypackage.repo.ProductRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public Product addProduct(Product product) 
    {
        return productRepo.save(product);
    }

    public List<Product> getAllProducts() 
    {
        return productRepo.findAll();
    }

    public Product getProductById(Long id) 
    {
        return productRepo.findById(id).orElse(null);
    }

    public List<Product> getProductsByCategory(String category) 
    {
        return productRepo.findByCategory(category);
    }

    public List<Product> searchProduct(String productName) 
    {
        return productRepo.findByProductNameContainingIgnoreCase(productName);
    }

    public Product updateProduct(Product product) 
    {
        return productRepo.save(product);
    }

    public void deleteProduct(Long id) 
    {
        productRepo.deleteById(id);
    }
}