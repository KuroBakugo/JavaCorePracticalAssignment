import Task4.Order;
import Task4.OrderProcessor;
import Task4.ProductStat;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );

        OrderProcessor processor = new OrderProcessor();
        List<ProductStat> topProducts = processor.getTop3MostExpensiveProducts(orders);

        // Выводим результат
        System.out.println("=== Три самых дорогих продукта и их общая стоимость ===\n");

        for (int i = 0; i < topProducts.size(); i++) {
            ProductStat product = topProducts.get(i);
            System.out.printf("%d. %s - Total Cost: $%.2f%n",
                    i + 1,
                    product.getProduct(),
                    product.getTotalCost());
        }

        // Дополнительно: вывод всех заказов для наглядности
        System.out.println("\n=== Все заказы ===");
        orders.forEach(System.out::println);
    }
}