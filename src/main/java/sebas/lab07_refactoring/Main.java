package sebas.lab07_refactoring;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // === 1. CREAR CLIENTE ===
        Customer customer = new Customer("Ana Gómez", "987654321");

        // === 2. CREAR ÍTEMS ===
        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem("Laptop", 2500.0, 1));
        items.add(new OrderItem("Mouse", 50.0, 2));

        // === 3. CREAR ORDEN  ===
        Order order = new Order("ORD-001", customer, items);

        // === 4. PROCESAR ORDEN (Ejercicio 2.1) ===
        OrderService orderService = new OrderService();
        orderService.processOrder(order);

        // === 5. PROBAR PriceCalculator (Ejercicio 2.3) ===
        System.out.println("\n--- Prueba PriceCalculator ---");
        PriceCalculator calculator = new PriceCalculator(100.0, 12); 
        System.out.println("Total con descuento e IGV: $" + calculator.calculateTotal());
    }
}