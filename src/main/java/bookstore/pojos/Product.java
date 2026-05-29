package bookstore.pojos;

import java.io.Serializable;
import java.util.UUID;

public abstract class Product extends Editable implements SaleableItem, Serializable {
    private String productId;

    public Product() {
        setProductId(UUID.randomUUID().toString());
    }

    public Product(String productId) {
        this.productId = productId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId='" + productId + '\'' +
                "} ";
    }
}