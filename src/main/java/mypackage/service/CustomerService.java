package mypackage.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.entity.Customer;
import mypackage.repo.CustomerRepo;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public Customer register(Customer customer) 
    {
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomers() 
    {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id) 
    {
        return customerRepo.findById(id).orElse(null);
    }

    public Customer login(String email) 
    {
        return customerRepo.findByEmail(email);
    }

    public Customer updateCustomer(Customer customer) 
    {
        return customerRepo.save(customer);
    }

    public void deleteCustomer(Long id) 
    {
        customerRepo.deleteById(id);
    }
}