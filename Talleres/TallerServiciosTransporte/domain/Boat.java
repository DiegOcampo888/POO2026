package domain;

/**
 * Represents a boat transport service extending Taxi with an additional boarding fee.
 */
public class Boat extends Taxi {

    private double fixedPrice;

    public Boat(int id, double baseFare, double pricePerKm, double distanceKm, double fixedPrice) {
        super(id, baseFare, pricePerKm, distanceKm);
        setFixedPrice(fixedPrice);
    }

    public double getFixedPrice() {
        return fixedPrice;
    }

    public void setFixedPrice(double fixedPrice) {
        validateNonNegative(fixedPrice, "Fixed price");
        this.fixedPrice = fixedPrice;
    }

    @Override
    public double calculateFare() {
        return super.calculateFare() + fixedPrice;
    }

    @Override
    public String toString() {
        return super.toString() + ", fixedPrice=" + fixedPrice;
    }
}

