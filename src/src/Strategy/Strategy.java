package Strategy;

import model.Product;

public interface Strategy {

    public double bid(String bidValue);
    public Product announceProduct(Product product);
    public void purchaseProduct(Product product);
    public void resellProduct(Product product);
    public void checkBudget();
    public void checkHistory();

}
