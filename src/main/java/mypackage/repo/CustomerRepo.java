package mypackage.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Long> 
{
	Customer findByEmail(String email);
}
