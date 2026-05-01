package service;

import model.*;
import util.DistanceUtil;

import java.util.*;

public class TelecomService {

    private Map<Integer, Address> addresses = new HashMap<>();
    private Map<String, Subscriber> subs = new HashMap<>();
    private Map<String, Subscriber> deviceMap = new HashMap<>();
    private Map<String, double[]> towers = new HashMap<>();

    // ───────── SEED DATA ─────────
    public void seed() {

        addresses.put(1, new Address("Mumbai", "Mumbai", "400053", 19.07, 72.87));
        addresses.put(2, new Address("Pune", "Pune", "411005", 18.52, 73.85));
        addresses.put(3, new Address("Bangalore", "Bangalore", "560066", 12.97, 77.59));
        addresses.put(4, new Address("Kolkata", "Kolkata", "700091", 22.57, 88.36));
        addresses.put(5, new Address("Delhi", "New Delhi", "110001", 28.61, 77.20));
        addresses.put(6, new Address("Guwahati", "Guwahati", "781006", 26.14, 91.77));

        towers.put("Tower-A", new double[]{18.52, 73.85});
        towers.put("Tower-B", new double[]{19.07, 72.87});
        towers.put("Tower-C", new double[]{12.97, 77.59});
        towers.put("Tower-D", new double[]{22.57, 88.36});
        towers.put("Tower-E", new double[]{28.61, 77.20});
        towers.put("Tower-F", new double[]{26.14, 91.77});
    }

    // ───────── HELPER METHODS ─────────
    private double distance(Address a, double[] t) {
        return Math.sqrt(Math.pow(a.getX() - t[0], 2) +
                         Math.pow(a.getY() - t[1], 2));
    }

    private String nearestTower(Address a) {
        return towers.entrySet().stream()
                .min(Comparator.comparingDouble(e -> distance(a, e.getValue())))
                .map(Map.Entry::getKey)
                .orElse("No Tower");
    }

    public void showAddresses() {
        addresses.forEach((k, v) -> System.out.println(k + ". " + v));
    }

    // ───────── ADD SUBSCRIBER ─────────
    public void addSubscriber(String id, String name, int addressChoice) {

        if (subs.containsKey(id)) {
            System.out.println("Subscriber already exists");
            return;
        }

        Address addr = addresses.get(addressChoice);

        if (addr == null) {
            System.out.println("Invalid address choice");
            return;
        }

        Subscriber s = new Subscriber(id, name, addr);
        subs.put(id, s);

        System.out.println("Assigned Tower: " + nearestTower(addr));
    }

    // ───────── ADD DEVICE ─────────
    public void addDevice(String subId, String deviceId) {

        Subscriber s = subs.get(subId);

        if (s == null) {
            System.out.println("Subscriber not found");
            return;
        }

        if (deviceMap.containsKey(deviceId)) {
            System.out.println("Device already exists");
            return;
        }

        Device d = new Device(deviceId);

        double dist = distance(s.getAddress(),
                towers.get(nearestTower(s.getAddress())));

        double signal = 5 - (dist * 0.5);
        signal = Math.max(0, Math.min(5, signal));

        d.setSignal(signal);

        s.getDevices().add(d);
        deviceMap.put(deviceId, s);

        System.out.println("Device added with Signal: " + signal);
    }

    // ───────── ADD USAGE (WITH DEVICE CHECK) ─────────
    public void addUsage(String subId, String deviceId, int hours) {

        Subscriber s = subs.get(subId);

        if (s == null) {
            System.out.println("Subscriber not found");
            return;
        }

        // If multiple devices → validate device
        if (s.getDevices().size() > 1) {

            boolean found = false;

            for (Device d : s.getDevices()) {
                if (d.getId().equals(deviceId)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Invalid Device ID for this subscriber");
                return;
            }
        }

        s.addUsageByHours(hours);

        System.out.println("Total Usage: " + s.getUsageMB() + " MB");
        System.out.println("Bill: ₹" + s.calculateBill());
    }

    // ───────── SHOW ALL ─────────
    public void showAll() {

        subs.values().forEach(s -> {
            System.out.println(s);
            s.getDevices().forEach(d -> System.out.println("  " + d));
        });
    }

    // ───────── ANALYTICS ─────────
    public void analytics() {

        System.out.println("\n--- Analytics Dashboard ---");

        subs.values().stream()
                .max(Comparator.comparingInt(Subscriber::getUsageMB))
                .ifPresent(s -> System.out.println("Top User: " + s.getName()));

        double avg = subs.values().stream()
                .mapToInt(Subscriber::getUsageMB)
                .average().orElse(0);

        System.out.println("Average Usage (MB): " + avg);

        long heavy = subs.values().stream()
                .filter(s -> s.getUsageMB() > 2000)
                .count();

        System.out.println("Heavy Users (>2000 MB): " + heavy);
    }

    // ───────── SEARCH ─────────
    public void searchByCity(String city) {

        subs.values().stream()
                .filter(s -> s.getAddress().getCity().equalsIgnoreCase(city))
                .forEach(System.out::println);
    }

    public void searchHeavyUsers() {

        subs.values().stream()
                .filter(s -> s.getUsageMB() > 2000)
                .forEach(System.out::println);
    }

    // ───────── DEVICE INFO ─────────
    public void deviceInfo(String deviceId, int choice) {

        Subscriber s = deviceMap.get(deviceId);

        if (s == null) {
            System.out.println("No owner found");
            return;
        }

        switch (choice) {
            case 1 -> System.out.println(s.getName());
            case 2 -> System.out.println(s.getAddress());
            case 3 -> System.out.println(s.getUsageMB() + " MB");
            case 4 -> System.out.println("₹" + s.calculateBill());
            default -> System.out.println("Invalid choice");
        }
    }
}