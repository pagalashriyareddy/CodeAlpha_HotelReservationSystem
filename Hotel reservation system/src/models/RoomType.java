package models;

public enum RoomType {
    STANDARD(100.0),
    DELUXE(200.0),
    SUITE(350.0);

    private final double basePrice;

    RoomType(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getBasePrice() {
        return basePrice;
    }
}
