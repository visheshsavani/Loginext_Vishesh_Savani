package service;

import model.Driver;
import model.Order;
import java.util.PriorityQueue;

public class DeliveryService {
    private final PriorityQueue<Driver> driverQueue;

    public DeliveryService(int totalDrivers) {
        driverQueue = new PriorityQueue<>(
            (a, b) -> (a.getAvailableAt() == b.getAvailableAt())
                      ? a.getDriverId() - b.getDriverId()
                      : a.getAvailableAt() - b.getAvailableAt()
        );

        for (int i = 1; i <= totalDrivers; i++) {
            driverQueue.offer(new Driver(i, 0));
        }
    }

    public String assignOrder(Order order) {
        Driver driver = driverQueue.peek();
        if (driver != null && driver.getAvailableAt() <= order.getOrderTime()) {
            driverQueue.poll();
            int finishTime = order.getOrderTime() + order.getTravelTime();
            driver.setAvailableAt(finishTime);
            driverQueue.offer(driver);
            return "C" + order.getCustomerId() +
                   " - D" + driver.getDriverId() +
                   " (Status: Busy, until time " + finishTime + ")";
        }
        return "C" + order.getCustomerId() + " - No Food :-(";
    }

    public void printFinalDriverStatus(int lastOrderTime) {
        System.out.println("\n--- Final Driver Status ---");
        for (Driver driver : driverQueue) {
            String status = driver.getStatus(lastOrderTime);
            System.out.println("Driver D" + driver.getDriverId() +
                               " | Available At: " + driver.getAvailableAt() +
                               " | Status: " + status);
        }
    }
}


