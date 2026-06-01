import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderNumber;
    private String customerName;
    private List<OrderItem> items = new ArrayList<>();

    public Order(String orderNumber, String customerName) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
    }

    public String getOrderNumber() { return orderNumber; }
    public String getCustomerName() { return customerName; }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    // Рахуємо загальну суму всього замовлення
    public double total() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.total();
        }
        return sum;
    }

    // СТАТИЧНИЙ ВКЛАДЕНИЙ КЛАС (Static Nested Class)
    public static class OrderItem {
        private String productName;
        private double unitPrice;
        private int quantity;

        public OrderItem(String productName, double unitPrice, int quantity) {
            this.productName = productName;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
        }

        // Рахуємо суму конкретної позиції
        public double total() {
            return unitPrice * quantity;
        }
    }
}
