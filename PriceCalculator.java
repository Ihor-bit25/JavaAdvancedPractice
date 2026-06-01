public class PriceCalculator {
    // Метод приймає замовлення та стратегію (поведінку) у вигляді лямбди
    public double calculate(ServiceOrder order, PriceStrategy strategy) {
        return strategy.calculate(order);
    }
}
