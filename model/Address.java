package model;

public final class Address {
    private final String street, city, pin;
    private final double x, y;

    public Address(String street, String city, String pin, double x, double y) {
        this.street = street;
        this.city = city;
        this.pin = pin;
        this.x = x;
        this.y = y;
    }

    public String getCity() { return city; }
    public double getX() { return x; }
    public double getY() { return y; }

    public String toString() {
        return street + ", " + city + " - " + pin;
    }
}