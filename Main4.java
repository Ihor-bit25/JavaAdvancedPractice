public class Main4 {
    public static void main(String[] args) {
        LibraryAccount account = new LibraryAccount("Jan Nowak", 3, 5);

        // Магія синтаксису: створюємо калькулятор, прив'язаний до конкретного account
        LibraryAccount.FineCalculator calculator = account.new FineCalculator();

        double fine = calculator.calculate();

        // Реалізуємо друк через лямбду
        MessagePrinter printer = message -> System.out.println("[BIBLIOTEKA] " + message);
        printer.print("Czytelnik: " + account.getReaderName() + ", opłata: " + fine + " zł");
    }
}
