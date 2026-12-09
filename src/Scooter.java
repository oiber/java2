
public class Scooter {
    public static final String TARIFF_MINUTE = "MINUTE";
    public static final String TARIFF_HOURLY = "HOURLY";
    public static final String TARIFF_DAILY = "DAILY";

    private static final double MINUTE_MULTIPLIER = 1.0;
    private static final double HOURLY_MULTIPLIER = 2.0;
    private static final double DAILY_MULTIPLIER = 5.0;
    private static final double PREMIUM_HELMET_MULTIPLIER = 1.5; // премиум шлем дороже на 50%

    private final String model;
    private final double basePrice;
    private String tariff;
    private Helmet appliedHelmet = null;

    /** Основной конструктор. */
    public Scooter(String model, double basePrice, String tariff) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Модель не может быть пустой");
        }
        if (basePrice < 0) {
            throw new IllegalArgumentException("Базовая стоимость не может быть отрицательной");
        }
        this.model = model;
        this.basePrice = basePrice;
        setTariff(tariff);
    }

    /** Дополнительный конструктор: тариф по умолчанию — поминутный. */
    public Scooter(String model, double basePrice) {
        this(model, basePrice, TARIFF_MINUTE);
    }

    /** 1) Цена самоката с учётом тарифа. */
    public double calculateFinalPrice() {
        double multiplier = switch (tariff) {
            case TARIFF_MINUTE -> MINUTE_MULTIPLIER;
            case TARIFF_HOURLY -> HOURLY_MULTIPLIER;
            case TARIFF_DAILY -> DAILY_MULTIPLIER;
            default -> throw new IllegalStateException("Неизвестный тариф: " + tariff);
        };
        return round(basePrice * multiplier);
    }

    /** 2) Привязывает обычный шлем и возвращает суммарную стоимость. */
    public double calculateFinalPrice(Helmet helmet) {
        return calculateFinalPrice(helmet, false);
    }

    /** 3) Привязывает шлем; премиум-шлем дороже на 50%. */
    public double calculateFinalPrice(Helmet helmet, boolean isPremium) {
        if (helmet == null) {
            throw new IllegalArgumentException("Шлем не может быть null");
        }
        appliedHelmet = helmet;
        double helmetCost = isPremium
                ? helmet.getPrice() * PREMIUM_HELMET_MULTIPLIER
                : helmet.getPrice();
        return round(calculateFinalPrice() + helmetCost);
    }

    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public String getModel() {
        return model;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTariff() {
        return tariff;
    }

    public void setTariff(String tariff) {
        if (!TARIFF_MINUTE.equals(tariff) && !TARIFF_HOURLY.equals(tariff)
                && !TARIFF_DAILY.equals(tariff)) {
            throw new IllegalArgumentException("Неизвестный тариф: " + tariff);
        }
        this.tariff = tariff;
    }

    public Helmet getAppliedHelmet() {
        return appliedHelmet;
    }
}
