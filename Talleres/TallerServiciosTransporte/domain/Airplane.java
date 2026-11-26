package domain;

/**
 * Represents an airplane transport service charged by base fare plus luggage weight.
 */
public class Airplane extends TransportService {

    private double baseFare;
    private double pricePerKg;
    private double luggageWeightKg;

    public Airplane(int id, double baseFare, double pricePerKg, double luggageWeightKg) {
        super(id);
        setBaseFare(baseFare);
        setPricePerKg(pricePerKg);
        setLuggageWeightKg(luggageWeightKg);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        validateNonNegative(baseFare, "Base fare");
        this.baseFare = baseFare;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public void setPricePerKg(double pricePerKg) {
        validateNonNegative(pricePerKg, "Price per kg");
        this.pricePerKg = pricePerKg;
    }

    public double getLuggageWeightKg() {
        return luggageWeightKg;
    }

    public void setLuggageWeightKg(double luggageWeightKg) {
        validateNonNegative(luggageWeightKg, "Luggage weight (kg)");
        this.luggageWeightKg = luggageWeightKg;
    }

    @Override
    public double calculateFare() {
        return baseFare + pricePerKg * luggageWeightKg;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", baseFare=" + baseFare
                + ", pricePerKg=" + pricePerKg
                + ", luggageWeightKg=" + luggageWeightKg;
    }
}

