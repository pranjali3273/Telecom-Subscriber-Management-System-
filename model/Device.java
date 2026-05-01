package model;

public class Device {
    private final String id;
    private double signal;

    public Device(String id) {
        this.id = id;
    }

    public String getId() { return id; }
    public void setSignal(double signal) { this.signal = signal; }

    public String toString() {
        return "Device[" + id + ", Signal=" + String.format("%.2f", signal) + "]";
    }
}