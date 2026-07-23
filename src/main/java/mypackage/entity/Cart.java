package mypackage.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "cart")
public class Cart 
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long cartId;
    private Long customerId;
    private Long productId;
    private Integer quantity;
    private Double totalPrice;

    public Cart() 
    {
    }

    public Cart(Long cartId, Long customerId, Long productId,
                Integer quantity, Double totalPrice) 
    {
        this.cartId = cartId;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public Long getCartId() {
        return cartId;
    }

    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }
}