package mypackage.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.entity.Order;
import mypackage.repo.OrderRepo;

@Service
public class OrderService 
{

    @Autowired
    private OrderRepo orderRepo;

    public Order placeOrder(Order order)
    {
        return orderRepo.save(order);
    }

    public List<Order> getAllOrders() 
    {
        return orderRepo.findAll();
    }

    public List<Order> getOrdersByCustomer(Long customerId) 
    {
        return orderRepo.findByCustomerId(customerId);
    }

    public Order getOrderById(Long id) 
    {
        return orderRepo.findById(id).orElse(null);
    }

    public Order updateOrder(Order order) 
    {
        return orderRepo.save(order);
    }

    public void deleteOrder(Long id) 
    {
        orderRepo.deleteById(id);
    }
}