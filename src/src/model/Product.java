package model;

import user.User;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Product implements Runnable {

    private final String name;
    private final String description;
    private double bidPrice;
    private int bidTime;
    private List<User> bidders = new ArrayList<>();

    public Product(String name, String description, double bidPrice, int bidTime, List<User> bidders) {
        this.name = name;
        this.description = description;
        this.bidPrice = bidPrice;
        this.bidTime = bidTime;
        this.bidders = bidders;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getbidPrice() {
        return bidPrice;
    }

    public void setBidPrice(double bidPrice) {
        if (this.bidPrice >= bidPrice){
            this.bidPrice = bidPrice;
        }
        else{
            System.out.println("Bid too low!");
        }
    }

    public int getBidTime() {
        return bidTime;
    }

    void startTimer(){

    }

    void addBidder(User user){
        bidders.add(user);

    }

    @Override
    public void run() {

    }


}