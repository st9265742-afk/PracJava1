import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
public class Cart {

    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public boolean removeProductById(int id) {
        return products.removeIf(product -> product.getId() == id);
    }

    public double getTotalPrice() {
        double total = 0;

        for (Product product : products) {
            total += product.getPrice();
        }

        return total;
    }

    // Власний геттер залишено навмисно: повертає копію, щоб не відкривати внутрішній список.
    // Lombok не генерує метод, якщо він уже існує.
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public void clear() {
        products.clear();
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Кошик містить:\n");

        for (Product product : products) {
            sb.append(product.toString()).append("\n");
        }

        sb.append("Загальна вартість: ").append(getTotalPrice());

        return sb.toString();
    }
}
