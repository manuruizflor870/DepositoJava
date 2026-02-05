package cuentas;

public class Main {

    public static void main(String[] args) {
        CCuenta cuenta1;
        // Instanciación de la cuenta
         cuenta1 = new CCuenta("Antonio López","1000-2365-85-1230456789",2500,0);
         // PUNTO 2.3 3. Me aseguro que el método sea llamado desde main.
         // PUNTO 2.5 2. Ajusta las llamadas al método para incluir este nuevo parámetro
         // Se le pasa un valor float (por ejemplo, 2500.0f)
        operativa_cuenta(cuenta1, 2500.0f);
    }    
    // PUNTO 2.3 1. Creo un método llamado operativa_cuenta en la clase Main 
    // PUNTO 2.5 1. Actualiza el método operativa_cuenta para incluir el parámetro cantidad
    public static void operativa_cuenta(CCuenta cuenta1, float cantidad) {
        double saldoActual;
        // PUNTO 2.3 2. Muevo las operaciones relacionadas con cuenta1 a este método.
        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es"+ saldoActual );

        try {
            cuenta1.retirar(2500);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }
        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(695);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }
    }
}
