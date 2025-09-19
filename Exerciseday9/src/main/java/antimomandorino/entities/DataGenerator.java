package antimomandorino.entities;

import com.github.javafaker.Faker;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

public class DataGenerator {

    private static Faker faker = new Faker();

    public static List<Customer> generateCustomers(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> new Customer(
                        faker.number().randomNumber(),
                        faker.name().fullName(),
                        faker.number().numberBetween(1, 3)
                )).toList();
    }

    public static List<Product> generateProducts(int count) {

        String[] categories = {"Book", "Toys", "Baby"};
        Random random = new Random();

        return IntStream.range(0, count)
                .mapToObj(i -> new Product(
                        faker.number().randomNumber(),
                        faker.commerce().productName(),
                        categories[random.nextInt(categories.length)],
                        faker.number().randomDouble(2, 1, 1000)
                )).toList();
    }

    public static List<Order> generateOrders(int count, List<Customer> customers, List<Product> allProducts) {
        Random random = new Random();
        return IntStream.range(0, count)
                .mapToObj(i -> {
                    Customer randomCustomer = customers.get(random.nextInt(customers.size()));
                    int numProductsInOrder = random.nextInt(5) + 1;
                    List<Product> productsInOrder = IntStream.range(0, numProductsInOrder)
                            .mapToObj(j -> allProducts.get(random.nextInt(allProducts.size())))
                            .toList();

                    LocalDate orderDate = faker.date().birthday().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    LocalDate deliveryDate = orderDate.plusDays(faker.number().numberBetween(1L, 10L));

                    return new Order(
                            faker.number().randomNumber(),
                            faker.options().option("Shipped", "Delivered", "Processing"),
                            orderDate,
                            deliveryDate,
                            productsInOrder,
                            randomCustomer
                    );
                }).toList();
    }
}
