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

import mypackage.entity.Cart;
import mypackage.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController 
{
    @Autowired
    private CartService cartService;

    @PostMapping
    public Cart addToCart(@RequestBody Cart cart) 
    {
        return cartService.addToCart(cart);
    }

    @GetMapping("/{customerId}")
    public List<Cart> getCart(@PathVariable Long customerId) 
    {
        return cartService.getCartByCustomer(customerId);
    }

    @PutMapping
    public Cart updateCart(@RequestBody Cart cart) 
    {
        return cartService.updateCart(cart);
    }

    @DeleteMapping("/{id}")
    public String removeCart(@PathVariable Long id) 
    {
        cartService.removeCart(id);
        return "Cart Item Removed Successfully";
    }
}