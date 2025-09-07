package StrategyPattern;

import DataModels.Order;

public class PercentageDiscount implements DiscountStrategy {
    private double percent;


    public PercentageDiscount(double percent){
        this.percent = percent;
    }

    @Override
    public double applyDiscount(Order order) {
        return order.getTotalPrice()*((100 - percent )/100);
    }
    
}
