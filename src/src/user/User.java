package user;

import Strategy.Store;
import Strategy.Strategy;
import model.Product;

import java.util.ArrayList;
import java.util.List;

public abstract class User implements Runnable {

    private List<Product> purchasedProduct = new ArrayList<>();
    private Store store;
    private final String name;
    private Strategy strategy;


    public User(String name, Store store, List<Product> purchasedProduct) {
        this.name = name;
        this.store = store;
        this.purchasedProduct = purchasedProduct;
    }

    public void changeStrategy(Strategy strategy){
        this.strategy = strategy;
    }

    public String getName() {
        return name;
    }

    public void purchaseProduct(Product product) {
        purchasedProduct.add(product);
    }

    public void resellProduct(Product product){
        purchasedProduct.remove(product);
    }

    public double executeBid(String bidValue){
        return strategy.bid(bidValue);
    }

    public Product executeAnnounceProduct(Product product){
        return strategy.announceProduct(product);
    }

    public void executePurchaseProduct(Product product){
        strategy.purchaseProduct(product);
    }

    public void executeResellProduct(Product product){
        strategy.resellProduct(product);
    }

    public abstract void executeCheckBudget(){
        strategy.checkBudget();
    }

    public abstract void executeCheckHistory(){
        strategy.checkHistory();
    }

}
