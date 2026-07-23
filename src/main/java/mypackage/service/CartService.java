package mypackage.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.entity.Cart;
import mypackage.repo.CartRepo;

@Service
public class CartService 
{

    @Autowired
    private CartRepo cartRepo;

    public Cart addToCart(Cart cart) 
    {
        return cartRepo.save(cart);
    }

    public List<Cart> getCartByCustomer(Long customerId) 
    {
        return cartRepo.findByCustomerId(customerId);
    }

    public Cart updateCart(Cart cart) 
    {
        return cartRepo.save(cart);
    }

    public void removeCart(Long id)
    {
        cartRepo.deleteById(id);
    }
}
