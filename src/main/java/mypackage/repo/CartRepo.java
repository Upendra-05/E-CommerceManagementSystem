package mypackage.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Cart;

public interface CartRepo extends JpaRepository<Cart, Long> 
{
    List<Cart> findByCustomerId(Long customerId);

}
