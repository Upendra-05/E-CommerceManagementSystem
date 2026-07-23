package mypackage.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Order;

public interface OrderRepo extends JpaRepository<Order, Long> 
{
	List<Order> findByCustomerId(Long customerId);
}
