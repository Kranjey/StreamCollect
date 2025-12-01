import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0),
                new Order("Tablet", 450.0),
                new Order("Monitor", 300.0),
                new Order("Keyboard", 100.0),
                new Order("Monitor", 350.0)
        );
        Map<String, Double> productTotalCosts = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProduct,
                        Collectors.summingDouble(Order::getCost)
                ));
        List<Map.Entry<String, Double>> topThreeProducts = productTotalCosts.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Три самых дорогих продукта:");
        System.out.println("===========================");

        for (int i = 0; i < topThreeProducts.size(); i++) {
            Map.Entry<String, Double> entry = topThreeProducts.get(i);
            System.out.printf("%d. %s - Общая стоимость: $%.2f%n",
                    i + 1, entry.getKey(), entry.getValue());
        }

        System.out.println("\nДетальная информация:");
        System.out.println("======================");

        topThreeProducts.forEach(entry ->
                System.out.printf("Продукт: %-15s | Суммарная стоимость: $%8.2f%n",
                        entry.getKey(), entry.getValue()));

        System.out.println("\nПолная статистика по всем продуктам:");
        System.out.println("=====================================");

        productTotalCosts.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(entry ->
                        System.out.printf("Продукт: %-15s | Суммарная стоимость: $%8.2f%n",
                                entry.getKey(), entry.getValue()));
    }
}