package mypackage.repo;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import mypackage.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);

    List<Product> findByProductNameContainingIgnoreCase(String productName);

}