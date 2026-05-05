package utils;

import payload.*;
import java.util.ArrayList;
import java.util.List;

public class PayloadBuilder {

    public static OrderPayload buildSampleOrder() {
        // Create Address
        Address address = new Address("456 Oak Street", "Metropolis", "NY", "10001", "USA");

        // Create Customer
        Customer customer = new Customer("Jane Smith", "janesmith@example.com", "1-987-654-3210", address);

        // Create Items List
        List<Item> items = new ArrayList<>();
        items.add(new Item("A101", "Wireless Headphones", 1, 79.99));
        items.add(new Item("B202", "Smartphone Case", 2, 15.99));

        // Create Payment
        Payment payment = new Payment("credit_card", "txn_67890", 111.97, "USD");

        // Create Shipping
        Shipping shipping = new Shipping("standard", 5.99, "2024-11-15");

        // Create Order
        OrderPayload order = new OrderPayload(
                "12345",
                customer,
                items,
                payment,
                shipping,
                "processing",
                "2024-11-07T12:00:00Z"
        );

        return order;
    }
}
