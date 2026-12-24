package Strategy;

import model.Product;

public class OperationBid implements Strategy{

    @Override
    public double bid(String bidValue) {
        try {
            return Double.parseDouble(bidValue);
        } catch (NumberFormatException e) {
            System.out.println("Invalid value!");
        }
        return 0;
    }


    @Override
    public Product announceProduct(Product product) {
        return null;
    }

    @Override
    public void purchaseProduct(Product product) {

    }

    @Override
    public void resellProduct(Product product) {

    }

    @Override
    public void checkBudget() {

    }

    @Override
    public void checkHistory() {

    }
}
