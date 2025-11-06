/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sebas.lab07_refactoring;

/**
 *
 * @author jacks
 */
public class PriceCalculator {
    private double basePrice;
    private int quantity;
    
    public PriceCalculator(double basePrice, int quantity) {
        this.basePrice = basePrice;
        this.quantity = quantity;
    }
    
    public double calculateTotal() {
        return applyTax(subtractDiscount(getSubtotal()));
    }

    // Reemplaza la variable temporal "price"
    private double getSubtotal() {
        return basePrice * quantity;
    }

    // Reemplaza la variable temporal "discount"
    private double getDiscount() {
        double subtotal = getSubtotal();
        if (subtotal > 1000) {
            return subtotal * 0.15;
        } else if (subtotal > 500) {
            return subtotal * 0.10;
        } else {
            return subtotal * 0.05;
        }
    }

    // Reemplaza la variable temporal "subtotal"
    private double subtractDiscount(double amount) {
        return amount - getDiscount();
    }

    // Reemplaza la variable temporal "tax"
    private double applyTax(double amount) {
        return amount * 1.18;  // subtotal - descuento + 18% IGV
    }
}