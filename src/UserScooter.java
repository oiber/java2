/**
 * Самокат для физического лица.
 */
public class UserScooter extends Scooter {

    public UserScooter(String model, double basePrice, String tariff) {
        super(model, basePrice, tariff);
    }

    public UserScooter(String model, double basePrice) {
        super(model, basePrice);
    }

    @Override
    public double calculateFinalPrice() {
        return round(getBasePrice() * getTariffMultiplier());
    }
}
