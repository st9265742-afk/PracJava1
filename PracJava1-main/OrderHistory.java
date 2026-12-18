import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
public class OrderHistory {
    private final List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) {
        orders.add(order);
    }

    // Власний геттер повертає копію списку
    public List<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    public void showHistory() {

        if (orders.isEmpty()) {
            System.out.println("Історія замовлень порожня.");
            return;
        }

        System.out.println("\nІсторія замовлень:");

        for (int i = 0; i < orders.size(); i++) {
            System.out.println("\nЗамовлення №" + (i + 1));
            System.out.println(orders.get(i));
            System.out.println("----------------------");
        }
    }
}
