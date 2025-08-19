package model;

public class Order {
    private final int customerId;
    private final int orderTime;
    private final int travelTime;

    public Order(int customerId, int orderTime, int travelTime) {
        this.customerId = customerId;
        this.orderTime = orderTime;
        this.travelTime = travelTime;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getOrderTime() {
        return orderTime;
    }

    public int getTravelTime() {
        return travelTime;
    }
}
