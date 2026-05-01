package model;

import java.util.*;

public class Subscriber implements Comparable<Subscriber> {
    private final String id, name;
    private final Address address;
    private final List<Device> devices = new ArrayList<>();
    private int usageMB;

    public Subscriber(String id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Address getAddress() { return address; }
    public int getUsageMB() { return usageMB; }
    public List<Device> getDevices() { return devices; }

    public void addUsageByHours(int hours) {
        if (hours > 0) usageMB += hours * 200;
    }

    public double calculateBill() {
        return usageMB * (30.0 / 1000);
    }

    public int compareTo(Subscriber o) {
        return Integer.compare(o.getUsageMB(), this.getUsageMB());
    }

    public String toString() {
        return name + " | Usage=" + usageMB + " MB | Bill=₹" + calculateBill();
    }
}