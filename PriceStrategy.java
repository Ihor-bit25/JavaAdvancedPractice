@FunctionalInterface
public interface PriceStrategy {
    // Єдиний абстрактний метод - ознака функціонального інтерфейсу
    double calculate(ServiceOrder order);
}
