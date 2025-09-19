package antimomandorino;

import antimomandorino.entities.Customer;
import antimomandorino.entities.Order;
import antimomandorino.entities.Product;

import java.util.*;
import java.util.stream.Collectors;

import static antimomandorino.entities.DataGenerator.*;

public class Application {

    public static void main(String[] args) {


        List<Customer> customers = generateCustomers(3);
        List<Product> products = generateProducts(10);
        List<Order> orders = generateOrders(5, customers, products);

        System.out.println("--- Clienti Generati ---");
        customers.forEach(c -> System.out.println("ID: " + c.getId() + ", Nome: " + c.getName() + ", Tier: " + c.getTier()));

        System.out.println("\n--- Prodotti Generati ---");
        products.forEach(p -> System.out.println("ID: " + p.getId() + ", Nome: " + p.getName() + ", Categoria: " + p.getCategory() + ", Prezzo: " + p.getPrice()));

        System.out.println("\n--- Ordini Generati ---");
        orders.forEach(o -> {
            System.out.println("ID Ordine: " + o.getId() + ", Stato: " + o.getStatus() + ", Cliente: " + o.getCustomer().getName() + ", Prodotti: " + o.getProducts().size());
        });


        System.out.println("------------------//ESERCIZIO 1--------------------------");

        Map<Customer, List<Order>> ordersByCustomer = orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomer));
        ordersByCustomer.forEach((customer, orderList) -> {
            System.out.println("Cliente: " + customer.getName() + " Tier: " + customer.getTier());
            orderList.forEach(order -> System.out.println("  - Ordine ID: " + order.getId() + ", Stato: " + order.getStatus()));

        });

        System.out.println("------------------//ESERCIZIO 2--------------------------");

        Map<Customer, Double> totaleSalesByCustomer = orders.stream()
                .collect(Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.summingDouble(order -> order.getProducts()
                                        .stream().mapToDouble(Product::getPrice).sum()
                                )
                        )
                );

        totaleSalesByCustomer.forEach((customer, total) -> {
            System.out.println("Cliente: " + customer.getName());
            System.out.println("  Totale Speso: " + String.format("%.2f", total));
        });


        System.out.println("------------------//ESERCIZIO 3--------------------------");

        Optional<Double> maxPriceOptional = products.stream().map(product -> product.getPrice())
                .max(Comparator.naturalOrder());

        if (maxPriceOptional.isPresent()) {
            Double maxPrice = maxPriceOptional.get();
            List<Product> mostExpensiveProducts = products.stream()
                    .filter(p -> p.getPrice().equals(maxPrice)).toList();

            mostExpensiveProducts.forEach(p -> System.out.println("  - " + p.getName() + " (" + p.getCategory() + ")"));

        } else {

            System.out.println("La lista dei prodotti è vuota");
        }


        System.out.println("------------------//ESERCIZIO 4--------------------------");

        OptionalDouble averageOrderTotal = orders.stream()
                .mapToDouble(order -> order.getProducts().stream()
                        .mapToDouble(Product::getPrice).sum()).average();

        if (averageOrderTotal.isPresent()) {
            System.out.println("Media degli importi degli ordini: " + String.format("%.2f", averageOrderTotal.getAsDouble()));
        } else {
            System.out.println("Nessun ordine trovato per calcolare la media.");
        }

        System.out.println("------------------//ESERCIZIO 5--------------------------");

        Map<String, Double> totalCostByCategory = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory,
                        Collectors.summingDouble(Product::getPrice)));

        totalCostByCategory.forEach((category, total) -> {
            System.out.println("Categoria: " + category);
            System.out.println("  Costo totale: " + String.format("%.2f", total));

        });
    
    }


}
