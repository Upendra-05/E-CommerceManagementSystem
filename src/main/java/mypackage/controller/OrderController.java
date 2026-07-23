package mypackage.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mypackage.entity.Order;
import mypackage.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController
{
    @Autowired
    private OrderService orderService;

    @PostMapping
    public Order placeOrder(@RequestBody Order order) 
    {
        return orderService.placeOrder(order);
    }

    @GetMapping
    public List<Order> getAllOrders() 
    {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) 
    {
        return orderService.getOrderById(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<Order> getOrdersByCustomer(@PathVariable Long customerId) 
    {
        return orderService.getOrdersByCustomer(customerId);
    }

    @PutMapping
    public Order updateOrder(@RequestBody Order order) 
    {
        return orderService.updateOrder(order);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) 
    {
        orderService.deleteOrder(id);
        return "Order Deleted Successfully";
    }
}