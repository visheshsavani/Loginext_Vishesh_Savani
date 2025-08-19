package model;

public class Driver {
    private final int driverId;   
    private int availableAt;      

    public Driver(int driverId, int availableAt) {
        this.driverId = driverId;
        this.availableAt = availableAt;
    }

    public int getDriverId() {
        return driverId;
    }

    public int getAvailableAt() {
        return availableAt;
    }

    public void setAvailableAt(int availableAt) {
        this.availableAt = availableAt;
    }

    public String getStatus(int currentTime) {
        return (currentTime < availableAt) ? "Busy" : "Free";
    }
}
