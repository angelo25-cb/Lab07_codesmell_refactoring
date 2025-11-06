/*
 * 
 */
package sebas.lab07_refactoring;

public class PhoneNumber {
    private final String number;

    // Constructor: valida al crear
    public PhoneNumber(String number) {
        if (number != null && !number.matches("\\d{9}")) {
            throw new IllegalArgumentException("El número debe tener exactamente 9 dígitos");
        }
        this.number = number;
    }

    // Devuelve el número sin formato
    public String getRaw() {
        return number;
    }

    // ¿Es válido? 
    public boolean isValid() {
        return number != null && number.matches("\\d{9}");
    }

    // Nuevo formato
    public String getFormatted() {
        if (number == null || number.length() != 9) {
            return number;
        }
        return number.substring(0, 3) + "-" +
               number.substring(3, 6) + "-" +
               number.substring(6);
    }

    // para imprimir
    @Override
    public String toString() {
        return getFormatted();
    }
}