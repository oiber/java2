/**
 * Система учёта и точка входа.
 */
public class ScooterRegistry {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    /** Фиксирует оплаченный заказ (единственное место изменения статистики). */
    public static void registerOrder(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма заказа не может быть отрицательной");
        }
        totalOrdersCount++;
        totalRevenue += amount;
    }

    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void printGlobalStats() {
        System.out.println("===== Глобальная статистика =====");
        System.out.printf(java.util.Locale.US, "Заказов оформлено: %d%n", totalOrdersCount);
        System.out.printf(java.util.Locale.US, "Суммарная выручка: %.2f руб.%n", totalRevenue);
        System.out.println("=================================");
    }

    public static void main(String[] args) {
        Helmet helmet = new Helmet("Городской шлем", 50.0);

        Scooter s1 = new Scooter("Xiaomi Pro", 100.0, Scooter.TARIFF_HOURLY); // основной
        Scooter s2 = new Scooter("Ninebot Max", 120.0);                        // тариф по умолчанию
        Scooter s3 = new Scooter("Kugoo S3", 80.0, Scooter.TARIFF_DAILY);

        double p1 = s1.calculateFinalPrice();
        System.out.println(s1.getModel() + " (без шлема): " + p1);
        registerOrder(p1);

        double p2 = s2.calculateFinalPrice();
        System.out.println(s2.getModel() + " + обычный шлем: " + p2);
        registerOrder(p2);

        double p3 = s3.calculateFinalPrice(helmet, true);
        System.out.println(s3.getModel() + " + премиум шлем: " + p3);
        registerOrder(p3);

        printGlobalStats();
    }
}
