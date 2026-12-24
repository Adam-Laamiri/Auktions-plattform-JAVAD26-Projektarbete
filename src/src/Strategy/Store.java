package Strategy;

import model.Product;

import java.util.ArrayList;
import java.util.List;

public class Store {

    private List<Product> activeProducts = new ArrayList<>();

    public Store(List<Product> activeProducts) {
        this.activeProducts = activeProducts;
    }

    void addProduct(Product product){
        activeProducts.add(product);
    }

    void removeProduct(Product product){
        activeProducts.remove(product);
    }
}
