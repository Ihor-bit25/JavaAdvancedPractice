public class Main2 {
    public static void main(String[] args) {
        ServiceOrder order = new ServiceOrder("Firma Alfa", 10, 120.0);
        PriceCalculator calculator = new PriceCalculator();

        // Описуємо три різні стратегії розрахунку через короткі лямбда-вирази
        PriceStrategy standard = o -> o.hours() * o.hourRate();
        PriceStrategy discount = o -> o.hours() * o.hourRate() * 0.90; // -10%
        PriceStrategy weekend = o -> o.hours() * o.hourRate() * 1.25;  // +25%

        // Виводимо результати
        System.out.println("Cena standardowa: " + calculator.calculate(order, standard) + " PLN");
        System.out.println("Cena z rabatem:   " + calculator.calculate(order, discount) + " PLN");
        System.out.println("Cena weekendowa:  " + calculator.calculate(order, weekend) + " PLN");
    }
}
