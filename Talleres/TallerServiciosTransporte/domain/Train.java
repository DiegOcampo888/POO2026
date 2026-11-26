package domain;

/**
 * Represents a train transport service charged by distance traveled plus a fixed service fee.
 */
public class Train extends TransportService {

    private double pricePerKm;
    private double fixedPrice;
    private double distanceKm;

    public Train(int id, double fixedPrice, double pricePerKm, double distanceKm) {
        super(id);
        setFixedPrice(fixedPrice);
        setPricePerKm(pricePerKm);
        setDistanceKm(distanceKm);
    }

    public double getPricePerKm() {
        return pricePerKm;
    }

    public void setPricePerKm(double pricePerKm) {
        validateNonNegative(pricePerKm, "Price per km");
        this.pricePerKm = pricePerKm;
    }

    public double getFixedPrice() {
        return fixedPrice;
    }

    public void setFixedPrice(double fixedPrice) {
        validateNonNegative(fixedPrice, "Fixed price");
        this.fixedPrice = fixedPrice;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        validateNonNegative(distanceKm, "Distance (km)");
        this.distanceKm = distanceKm;
    }

    @Override
    public double calculateFare() {
        return pricePerKm * distanceKm + fixedPrice;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", fixedPrice=" + fixedPrice
                + ", pricePerKm=" + pricePerKm
                + ", distanceKm=" + distanceKm;
    }
}

