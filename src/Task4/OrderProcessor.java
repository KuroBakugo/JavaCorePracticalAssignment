package Task4;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class OrderProcessor {

    public List<ProductStat> getTop3MostExpensiveProducts(List<Order> orders) {
        if (orders == null || orders.isEmpty()) {
            return Collections.emptyList();
        }

        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProduct,
                        Collectors.summingDouble(Order::getCost)
                ))
                .entrySet().stream()
                .map(entry -> new ProductStat(entry.getKey(), entry.getValue()))
                .sorted((p1, p2) -> Double.compare(p2.getTotalCost(), p1.getTotalCost()))
                .limit(3)
                .collect(Collectors.toList());
    }
}