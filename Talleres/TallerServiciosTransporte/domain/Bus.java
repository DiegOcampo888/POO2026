package domain;

/**
 * Represents a bus transport service charged by a fixed price per passenger.
 */
public class Bus extends TransportService {

    private double fixedPrice;
    private int passengers;

    public Bus(int id, double fixedPrice, int passengers) {
        super(id);
        setFixedPrice(fixedPrice);
        setPassengers(passengers);
    }

    public double getFixedPrice() {
        return fixedPrice;
    }

    public void setFixedPrice(double fixedPrice) {
        validateNonNegative(fixedPrice, "Fixed price");
        this.fixedPrice = fixedPrice;
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        if (passengers <= 0) {
            throw new IllegalArgumentException("Passengers must be greater than 0.");
        }
        this.passengers = passengers;
    }

    @Override
    public double calculateFare() {
        return fixedPrice * passengers;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", fixedPrice=" + fixedPrice
                + ", passengers=" + passengers;
    }
}

