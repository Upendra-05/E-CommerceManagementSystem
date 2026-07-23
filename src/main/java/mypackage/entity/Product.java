package mypackage.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product 
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long productId;
    private String productName;
    private String description;
    private Double price;
    private Integer stock;
    private String brand;
    private String image;
    private String category;
    
    public Product() 
    {
    }

    public Product(Long productId, String productName, String description,
                   Double price, Integer stock, String brand,
                   String image, String category) 
    {
        this.productId = productId;
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.brand = brand;
        this.image = image;
        this.category = category;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
