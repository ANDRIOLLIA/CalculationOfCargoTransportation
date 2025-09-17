package org.example.model;

public class ResponseCreateOrder {
    private double totalPrice;
    private double minPrice = 5000;
    private String nameCurrency;

    public ResponseCreateOrder() {};

    public ResponseCreateOrder(double totalPrice, String nameCurrency) {
        this.totalPrice = totalPrice;
        this.nameCurrency = nameCurrency;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(double minPrice) {
        this.minPrice = minPrice;
    }

    public String getNameCurrency() {
        return nameCurrency;
    }

    public void setNameCurrency(String nameCurrency) {
        this.nameCurrency = nameCurrency;
    }

    @Override
    public String toString() {
        return "ResponseCreateOrder{" +
                "totalPrice=" + totalPrice +
                ", minPrice=" + minPrice +
                ", nameCurrency='" + nameCurrency + '\'' +
                '}';
    }
}