package cuentas;

/**
 * Clase principal que demuestra el uso de la clase CCuenta.
 *
 * @author Antonio López
 * @version 1.0
 */
public class Main {

    /**
     * Método principal. Punto de entrada de la aplicación.
     *
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        CCuenta cuenta1;

        cuenta1 = new CCuenta("Antonio López", "1000-2365-85-1230456789", 2500, 0);
        double saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es " + saldoActual);

        operativa_cuenta(cuenta1, 695);
    }

    /**
     * Realiza las operaciones bancarias sobre una cuenta:
     * retira 2300 unidades e ingresa la cantidad indicada.
     *
     * @param cuenta1  Objeto CCuenta sobre el que se opera.
     * @param cantidad Cantidad a ingresar en la cuenta (tipo float).
     */
    public static void operativa_cuenta(CCuenta cuenta1, float cantidad) {
        try {
            cuenta1.retirar(2300);
        } catch (Exception e) {
            System.out.print("Fallo al retirar: " + e.getMessage());
        }

        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(cantidad);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar: " + e.getMessage());
        }
    }
}
